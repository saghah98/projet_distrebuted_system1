@echo off
REM Main launcher - Simple interactive menu
setlocal enabledelayedexpansion

:MENU
cls
echo ============================================
echo   DISTRIBUTED CALCULATION SYSTEM
echo ============================================
echo.
echo What would you like to do?
echo.
echo 1. Start Server
echo 2. Connect as Client (Remote Control)
echo 3. Compile All
echo 4. View Server Logs
echo 5. Exit
echo.
set /p choice="Enter your choice (1-5): "

if "%choice%"=="1" goto START_SERVER
if "%choice%"=="2" goto START_CLIENT
if "%choice%"=="3" goto COMPILE_ALL
if "%choice%"=="4" goto VIEW_LOGS
if "%choice%"=="5" goto EXIT

echo.
echo Invalid choice! Please select 1-5.
timeout /t 2 >nul
goto MENU

:START_SERVER
cls
echo ============================================
echo   SERVER SETUP
echo ============================================
echo.
set /p port="Enter port number (press Enter for 5000): "
if "%port%"=="" set port=5000
echo.
echo Starting server on port %port%...
echo.
call start-server.bat %port%
goto MENU

:START_CLIENT
cls
echo ============================================
echo   CLIENT SETUP - REMOTE CONTROL
echo ============================================
echo.
echo Select client type:
echo 1. Java Client
echo 2. C Client
echo.
set /p clienttype="Enter choice (1 or 2): "

echo.
set /p serverip="Enter server IP address (press Enter for localhost): "
if "%serverip%"=="" set serverip=127.0.0.1

echo.
set /p serverport="Enter server port (press Enter for 5000): "
if "%serverport%"=="" set serverport=5000

echo.
echo Connecting to %serverip%:%serverport%...
echo.

if "%clienttype%"=="1" (
    call start-java-client.bat %serverip% %serverport%
) else if "%clienttype%"=="2" (
    call start-c-client.bat %serverip% %serverport%
) else (
    echo Invalid client type!
    pause
)
goto MENU

:COMPILE_ALL
cls
echo ========================================
echo Compiling all components...
echo ========================================
echo.

echo [1/3] Compiling Server...
cd server
javac Server.java ClientHandler.java Logger.java
if errorlevel 1 (
    echo ERROR: Server compilation failed!
) else (
    echo Server compiled successfully!
)
cd ..
echo.

echo [2/3] Compiling Java Client...
cd client-java
javac Client.java
if errorlevel 1 (
    echo ERROR: Java client compilation failed!
) else (
    echo Java client compiled successfully!
)
cd ..
echo.

echo [3/3] Compiling C Client...
cd client-c
if exist "Makefile" (
    make
) else (
    gcc client.c -o client.exe -lws2_32
)
if errorlevel 1 (
    echo ERROR: C client compilation failed!
    echo Make sure GCC is installed and in your PATH
) else (
    echo C client compiled successfully!
)
cd ..
echo.

echo ========================================
echo Compilation complete!
echo ========================================
pause
goto MENU

:VIEW_LOGS
cls
echo ========================================
echo   SERVER LOGS
echo ========================================
echo.
if exist "server\logs.txt" (
    type "server\logs.txt"
    echo.
    echo ========================================
) else (
    echo No logs found. Server hasn't been started yet.
    echo.
)
pause
goto MENU

:EXIT
cls
echo.
echo Thank you for using Distributed Calculation System!
echo Goodbye!
echo.
timeout /t 2 >nul
exit /b 0
