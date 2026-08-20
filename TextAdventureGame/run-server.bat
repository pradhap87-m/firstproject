@echo off
cd /d "%~dp0backend"
echo Compiling backend...
javac *.java
if errorlevel 1 (
    echo.
    echo Backend compilation failed.
    pause
    exit /b 1
)
echo.
echo Starting game server...
java GameServer
pause
