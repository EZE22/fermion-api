(ns fermion-api.core
  (:import (com.fermionapi Course)
           (java.time LocalDateTime)
           (java.time.format DateTimeFormatter))
  (:require [fermion-api.fermion-client :as fermion-client]
            [clojure.java.io :as io]
            [clojure.string :as str]
            [clojure.data.csv :as csv]))

(defn foo
  "I don't do a whole lot."
  [x]
  (println x "Hello, World!"))

(defn make-course
  "Builds a Course via Java interop and returns its id/title as a map,
  proving the Java class is reachable and callable from Clojure."
  [id title]
  (let [course (Course. id title)]
    {:id (.getId course)
     :title (.getTitle course)}))

(defn fetch-all-instructors
  "Calls Fermion's public/get-all-instructors endpoint and returns the
  list of instructors."
  []
  (:instructors (fermion-client/post-endpoint "public/get-all-instructors" {})))

(defn fetch-course-by-slug
  "Calls Fermion's public/get-course-metadata-by-slug endpoint and returns
  the course's metadata (title, description, instructors, course items, etc).
  post-endpoint already unwraps output.data, so no further :data extraction
  is needed here."
  [slug]
  (fermion-client/post-endpoint "public/get-course-metadata-by-slug"
                                 {:courseSlug slug}))

(defn fetch-student-course-progress
  "Calls Fermion's public/get-user-individual-course-progress endpoint and
  returns a student's progress on a specific course (completion percentage
  and per-item completion status). Both courseIdentifier and
  userIdentifier require a `type` discriminator field."
  [course-slug student-email]
  (:courseData (fermion-client/post-endpoint
                 "public/get-user-individual-course-progress"
                 {:courseIdentifier {:type "course-slug" :courseSlug course-slug}
                  :userIdentifier {:type "email" :email student-email}})))

(defn fetch-user-detailed-analytics
  "Calls Fermion's public/get-user-detailed-analytics-data endpoint and
  returns a user's personal data, product enrollments (with per-course
  completion percentage), and daily activity/XP data."
  [user-email]
  (fermion-client/post-endpoint "public/get-user-detailed-analytics-data"
                                  {:userEmail user-email}))

(defn fetch-user-courses-progress
  "Calls Fermion's public/get-user-all-courses-progress endpoint and returns
  coursesData as-is: for each enrolled course, its title,
  completionPercentageOutOf100, enrolledAt, and courseItems (each with
  :type and :isCompleted)."
  [email]
  (:coursesData (fermion-client/post-endpoint
                  "public/get-user-all-courses-progress"
                  {:userIdentifier {:type "email" :email email}})))

(defn- summarize-course-items
  "Groups a course's courseItems by :type and returns a map of
  type -> {:completed n :total n}."
  [course-items]
  (reduce-kv (fn [acc item-type items]
               (assoc acc item-type {:completed (count (filter :isCompleted items))
                                      :total (count items)}))
             {}
             (group-by :type course-items)))

(defn- tag-items-with-week
  "Walks course-items (from fetch-student-course-progress, in their
  original order) and tags each with :week, using every Resources item
  titled \"Week N: ...\" as a positional section boundary - that item
  and everything after it (until the next such boundary) gets that week
  number, regardless of what the item's own title says. Items before
  the first boundary (course-level front matter, e.g. a curriculum
  overview or classroom link) are tagged :week nil."
  [course-items]
  (:items
   (reduce (fn [{:keys [current-week items]} item]
             (let [week (if (= (:type item) "Resources")
                          (or (some-> (re-find #"(?i)^week\s+(\d+)" (:title item))
                                      second
                                      Integer/parseInt)
                              current-week)
                          current-week)]
               {:current-week week
                :items (conj items (assoc item :week week))}))
           {:current-week nil :items []}
           course-items)))

(defn weekly-item-breakdown
  "Groups a student's per-course courseItems (from
  fetch-student-course-progress) into weeks via tag-items-with-week, then
  summarizes each week's items by type (completed/total), reusing
  summarize-course-items. Returns a sorted vector of
  {:week n :by-type {type {:completed n :total n}}} maps. Items before
  the first \"Week N: ...\" boundary are dropped (they aren't part of
  any week)."
  [course-items]
  (->> course-items
       tag-items-with-week
       (remove #(nil? (:week %)))
       (group-by :week)
       (map (fn [[week items]]
              {:week week
               :by-type (summarize-course-items items)}))
       (sort-by :week)
       vec))

(defn- title->slug
  "get-user-all-courses-progress doesn't expose a course slug, but
  fetch-user-detailed-analytics's productEnrollmentsData does (matched
  by product/course title) - builds that lookup map."
  [product-enrollments]
  (into {} (map (juxt :productName :productSlug)) product-enrollments))

(defn build-student-report
  "Assembles a full progress report for a single student: personal info
  and aggregate activity totals from fetch-user-detailed-analytics, plus
  per-course progress (completion %, a courseItems type breakdown, and
  the course's slug) from fetch-user-courses-progress.

  Does not fetch per-course weekly item data here - that requires one
  extra fetch-student-course-progress call per course, which is only
  worth paying for the single course a caller like generate-course-report
  actually cares about, not every course of every student."
  [email]
  (let [{:keys [personalData activityData productEnrollmentsData]} (:details (fetch-user-detailed-analytics email))
        total-minutes (reduce + 0 (map :minutesSpent activityData))
        total-xp (reduce + 0 (map :xpEarned activityData))
        courses (fetch-user-courses-progress email)
        slug-lookup (title->slug productEnrollmentsData)]
    {:name (:name personalData)
     :email (:email personalData)
     :last-seen (:lastSeenAtIso personalData)
     :total-hours (/ total-minutes 60.0)
     :total-xp total-xp
     :courses (mapv (fn [course]
                       {:title (:title course)
                        :slug (get slug-lookup (:title course))
                        :completion-percent (:completionPercentageOutOf100 course)
                        :enrolled-at (:enrolledAt course)
                        :item-breakdown (summarize-course-items (:courseItems course))})
                     courses)}))

(defn- format-item-breakdown
  [item-breakdown]
  (->> item-breakdown
       (sort-by key)
       (map (fn [[item-type {:keys [completed total]}]]
              (str item-type ": " completed "/" total)))
       (str/join ", ")))

(defn- format-weekly-item-breakdown-table
  [course-title weekly-item-breakdown]
  (if (empty? weekly-item-breakdown)
    ""
    (str "\n\n**Weekly Item Breakdown - " course-title "**\n\n"
         "| Week | Type | Completed | Total |\n"
         "|---|---|---|---|\n"
         (str/join "\n"
                   (mapcat (fn [{:keys [week by-type]}]
                             (map (fn [[item-type {:keys [completed total]}]]
                                    (str "| " week " | " item-type " | " completed " | " total " |"))
                                  (sort-by key by-type)))
                           weekly-item-breakdown)))))

(defn- format-student-report-md
  [{:keys [name email last-seen total-hours total-xp courses]}]
  (str "## " name " (" email ")\n\n"
       "- **Last seen:** " last-seen "\n"
       "- **Total hours:** " (format "%.1f" (double total-hours)) "\n"
       "- **Total XP:** " total-xp "\n\n"
       "| Course | Completion % | Enrolled At | Item Breakdown |\n"
       "|---|---|---|---|\n"
       (str/join "\n"
                 (map (fn [{:keys [title completion-percent enrolled-at item-breakdown]}]
                        (str "| " title " | " (format "%.1f" (double (or completion-percent 0)))
                             " | " enrolled-at " | " (format-item-breakdown item-breakdown) " |"))
                      courses))
       (str/join (map (fn [{:keys [title weekly-item-breakdown]}]
                         (format-weekly-item-breakdown-table title weekly-item-breakdown))
                       courses))
       "\n"))

(def ^:private csv-header
  ["Name" "Email" "Last Seen" "Total Hours" "Total XP" "Course Title" "Completion %"
   "Quizzes Completed" "Quizzes Total" "Assignments Completed" "Assignments Total"
   "Videos Completed" "Videos Total"])

(defn- item-counts
  [item-breakdown item-type]
  (let [{:keys [completed total]} (get item-breakdown item-type {:completed 0 :total 0})]
    [completed total]))

(defn- student-csv-rows
  "One row per course for a single student's report, repeating the
  student's name/email/hours/XP columns on each row so the CSV stays
  flat."
  [{:keys [name email last-seen total-hours total-xp courses]}]
  (mapv (fn [{:keys [title completion-percent item-breakdown]}]
          (let [[quiz-c quiz-t] (item-counts item-breakdown "Quiz")
                [assign-c assign-t] (item-counts item-breakdown "Assignment")
                [video-c video-t] (item-counts item-breakdown "Video")]
            [name email last-seen
             (format "%.1f" (double total-hours))
             (str total-xp)
             title
             (format "%.1f" (double (or completion-percent 0)))
             quiz-c quiz-t assign-c assign-t video-c video-t]))
        courses))

(defn- write-csv-report
  [reports out-path]
  (with-open [writer (io/writer out-path)]
    (csv/write-csv writer (into [csv-header] (mapcat student-csv-rows reports)))))

(def ^:private weekly-csv-header
  ["Name" "Email" "Week" "Item Type" "Completed" "Total"])

(defn- weekly-csv-rows
  "One row per student per week per item type, across every course in
  the report that has a :weekly-item-breakdown."
  [{:keys [name email courses]}]
  (mapcat (fn [{:keys [weekly-item-breakdown]}]
            (mapcat (fn [{:keys [week by-type]}]
                      (map (fn [[item-type {:keys [completed total]}]]
                             [name email week item-type completed total])
                           (sort-by key by-type)))
                    weekly-item-breakdown))
          courses))

(defn- write-weekly-csv-report
  [reports out-path]
  (with-open [writer (io/writer out-path)]
    (csv/write-csv writer (into [weekly-csv-header] (mapcat weekly-csv-rows reports)))))

(defn generate-batch-report
  "Builds a progress report for each email in `emails` via
  build-student-report (one Fermion data pull per student). A failure on
  one email (bad email, no data, API error) is caught, logged as a
  warning, and skipped rather than aborting the whole batch.

  Writes that same set of results to two files under reports/ (directory
  created if needed), sharing one timestamp:
    - lms-report-<timestamp>.md  - one section per student
    - lms-report-<timestamp>.csv - one row per student per course

  Returns {:markdown <path> :csv <path>}.

  get-user-detailed-analytics-data is rate limited to 60 requests/minute;
  once the batch exceeds ~25 students, a small delay is added between
  students to stay under that limit."
  [emails]
  (let [throttle? (> (count emails) 25)
        reports (keep (fn [email]
                         (let [report (try
                                        (build-student-report email)
                                        (catch Exception e
                                          (println "WARNING: failed to build report for" email "-" (.getMessage e))
                                          nil))]
                           (when throttle? (Thread/sleep 1100))
                           report))
                       emails)
        _ (.mkdirs (io/file "reports"))
        timestamp (.format (LocalDateTime/now) (DateTimeFormatter/ofPattern "yyyyMMdd-HHmmss"))
        md-path (str "reports/lms-report-" timestamp ".md")
        csv-path (str "reports/lms-report-" timestamp ".csv")
        md-content (str "# LMS Student Progress Report\n\n"
                         "Generated: " (str (LocalDateTime/now)) "\n\n"
                         (str/join "\n---\n\n" (map format-student-report-md reports)))]
    (spit md-path md-content)
    (write-csv-report reports csv-path)
    (println "Wrote report for" (count reports) "of" (count emails) "students to" md-path "and" csv-path)
    {:markdown md-path :csv csv-path}))

(defn- slugify
  [s]
  (-> s
      str/lower-case
      (str/replace #"[^a-z0-9\s-]" "")
      (str/replace #"[\s-]+" "-")
      (str/replace #"^-+|-+$" "")))

(defn generate-course-report
  "Builds a single-course progress report across `emails`, using the same
  per-student layout as generate-batch-report (name/email header, last
  seen, total hours, total XP, and a course table) but scoped to just the
  course whose title matches `course-title` (case-insensitive) - each
  student's :courses is filtered down to that one match, with a
  :weekly-item-breakdown (per-week, per-type completed/total item
  counts, via fetch-student-course-progress + weekly-item-breakdown)
  added onto it. A student not enrolled in that course is skipped; a
  student whose data fails to load - including the extra course-progress
  fetch - is caught, logged as a warning, and skipped too.

  Writes both a timestamped pair and an overwritten \"latest\" pair
  (.md and .csv, in the same format generate-batch-report writes) under
  reports/<slugified-course-title>/, and prints a one-line summary
  (course, folder, student count). Returns {:folder <path> :count <n>}.

  get-user-detailed-analytics-data is rate limited to 60 requests/minute;
  once `emails` exceeds ~25 students, a small delay is added between
  students to stay under that limit (same as generate-batch-report)."
  [course-title emails]
  (let [throttle? (> (count emails) 25)
        reports (keep (fn [email]
                         (let [result (try
                                        (let [{:keys [courses] :as report} (build-student-report email)
                                              course (first (filter #(= (str/lower-case (:title %))
                                                                         (str/lower-case course-title))
                                                                     courses))]
                                          (when course
                                            (let [progress (fetch-student-course-progress (:slug course) email)
                                                  weekly (weekly-item-breakdown (:courseItems progress))]
                                              (assoc report :courses [(assoc course :weekly-item-breakdown weekly)]))))
                                        (catch Exception e
                                          (println "WARNING: failed to build report for" email "-" (.getMessage e))
                                          nil))]
                           (when throttle? (Thread/sleep 1100))
                           result))
                       emails)
        folder (str "reports/" (slugify course-title))]
    (if (empty? reports)
      (do
        (println "Course report for" course-title "-> no students included; no files written")
        {:folder folder :count 0})
      (let [_ (.mkdirs (io/file folder))
            timestamp (.format (LocalDateTime/now) (DateTimeFormatter/ofPattern "yyyyMMdd-HHmmss"))
            md-content (str "# Course Progress Report: " course-title "\n\n"
                             "Generated: " (str (LocalDateTime/now)) "\n\n"
                             (str/join "\n---\n\n" (map format-student-report-md reports)))]
        (spit (str folder "/lms-report-" timestamp ".md") md-content)
        (spit (str folder "/latest.md") md-content)
        (write-csv-report reports (str folder "/lms-report-" timestamp ".csv"))
        (write-csv-report reports (str folder "/latest.csv"))
        (write-weekly-csv-report reports (str folder "/weekly-activity-" timestamp ".csv"))
        (write-weekly-csv-report reports (str folder "/weekly-activity-latest.csv"))
        (println "Course report for" course-title "->" folder "|" (count reports) "students included")
        {:folder folder :count (count reports)}))))

(defn generate-all-reports
  [x]
  (str x))



