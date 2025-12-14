@echo off
REM Batch file to start the Java client

setlocal enabledelayedexpansion

cd /d "%~dp0"

if not exist "client-java\Client.java" (
    echo ERROR: Client.java not found!
    echo Make sure you're running this from the project root directory.
    pause
    exit /b 1
)

REM Check if client is compiled
if not exist "client-java\Client.class" (
    echo Compiling Java client...
    cd client-java
    javac Client.java
    if errorlevel 1 (
        echo ERROR: Compilation failed!
        cd ..
        pause
        exit /b 1
    )
    cd ..
    echo Compilation successful!
    echo.
)

REM Prompt for host and port or use command line arguments
set HOST=127.0.0.1
set PORT=5000

if not "%~1"=="" (
    set HOST=%~1
    if not "%~2"=="" set PORT=%~2
) else (
    echo.
    echo ===========================================
    echo   JAVA CLIENT - CONNECTION SETUP
    echo ===========================================
    echo.
    set /p HOST="Enter server IP address (press Enter for localhost): "
    if "!HOST!"=="" set HOST=127.0.0.1
    echo.
    set /p PORT="Enter server port (press Enter for 5000): "
    if "!PORT!"=="" set PORT=5000
    echo.
)

echo ========================================
echo   JAVA CLIENT
echo ========================================
echo Connecting to: %HOST%:%PORT%
echo ========================================
echo.

cd client-java
java Client %HOST% %PORT%

pause
endlocal
