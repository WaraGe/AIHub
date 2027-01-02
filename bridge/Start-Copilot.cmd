@echo off
cd /d "%~dp0"
where tailscale >nul || goto missing
where copilot.exe >nul || goto missing
where py >nul || goto missing
start "AIHub - Private HTTPS" cmd /k tailscale serve --https=8443 http://127.0.0.1:18431
py -3 bridge.py --copilot
pause
exit /b
:missing
echo Install Python with py launcher, Tailscale and standalone GitHub Copilot CLI.
pause
