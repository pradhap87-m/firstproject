@echo off
cd /d "%~dp0frontend"
echo Compiling frontend...
javac GameClient.java
if errorlevel 1 (
    echo.
    echo Frontend compilation failed.
    pause
    exit /b 1
)
echo.
echo Starting game client...
java GameClient
pause
