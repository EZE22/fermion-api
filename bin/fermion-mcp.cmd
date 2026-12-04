@echo off
cd /d "%~dp0.."
call "%USERPROFILE%\bin\lein.bat" run -m fermion-api.mcp-server
