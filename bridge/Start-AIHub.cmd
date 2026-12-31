@echo off
cd /d "%~dp0"
where tailscale >nul || goto missing
where ollama >nul || goto missing
where py >nul || goto missing
ollama list || goto missing
start "AIHub - Private HTTPS" cmd /k tailscale serve --https=8443 http://127.0.0.1:18431
py -3 bridge.py
pause
exit /b
:missing
echo Check Python 3 with py launcher, Tailscale and Ollama. Start Ollama before opening AIHub.
pause
