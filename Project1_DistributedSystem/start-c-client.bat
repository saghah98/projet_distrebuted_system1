@echo off
REM Batch file to start the C client

setlocal enabledelayedexpansion

cd /d "%~dp0"

if not exist "client-c\client.c" (
    echo ERROR: client.c not found!
    echo Make sure you're running this from the project root directory.
    pause
    exit /b 1
)

REM Check if client is compiled
if not exist "client-c\client.exe" (
    echo Compiling C client...
    cd client-c
    
    REM Try using make if Makefile exists
    if exist "Makefile" (
        make
        if errorlevel 1 (
            echo Make failed, trying gcc...
            gcc client.c -o client.exe -lws2_32
        )
    ) else (
        gcc client.c -o client.exe -lws2_32
    )
    
    if errorlevel 1 (
        echo ERROR: Compilation failed!
        echo Make sure GCC is installed and in your PATH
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
    echo   C CLIENT - CONNECTION SETUP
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
echo   C CLIENT
echo ========================================
echo Connecting to: %HOST%:%PORT%
echo ========================================
echo.

cd client-c
client.exe %HOST% %PORT%

pause
endlocal
