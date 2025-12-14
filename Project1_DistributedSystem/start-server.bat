@echo off
REM Batch file to start the calculation server
REM Usage: start-server.bat [port]
REM Default port: 5000

setlocal

cd /d "%~dp0"

if not exist "server\Server.java" (
    echo ERROR: Server.java not found!
    echo Make sure you're running this from the project root directory.
    pause
    exit /b 1
)

REM Check if server is compiled
if not exist "server\Server.class" (
    echo Compiling server...
    cd server
    javac Server.java ClientHandler.java Logger.java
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

REM Set port (default 5000)
set PORT=5000
if not "%~1"=="" (
    set PORT=%~1
) else (
    echo.
    set /p PORT="Enter port number (press Enter for default 5000): "
    if "%PORT%"=="" set PORT=5000
)

echo ========================================
echo   CALCULATION SERVER
echo ========================================
echo Port: %PORT%
echo Press Ctrl+C to stop the server
echo ========================================
echo.

cd server
java Server %PORT%

endlocal
