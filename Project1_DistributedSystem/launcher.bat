@echo off
REM Main launcher for the Distributed Calculation System
REM Provides an interactive menu to start server or clients

:MENU
cls
echo ========================================
echo   DISTRIBUTED CALCULATION SYSTEM
echo   Main Launcher
echo ========================================
echo.
echo 1. Start Server
echo 2. Start Java Client
echo 3. Start C Client
echo 4. Compile All
echo 5. View Server Logs
echo 6. Exit
echo.
set /p choice="Select option (1-6): "

if "%choice%"=="1" goto START_SERVER
if "%choice%"=="2" goto START_JAVA_CLIENT
if "%choice%"=="3" goto START_C_CLIENT
if "%choice%"=="4" goto COMPILE_ALL
if "%choice%"=="5" goto VIEW_LOGS
if "%choice%"=="6" goto EXIT

echo Invalid choice!
timeout /t 2 >nul
goto MENU

:START_SERVER
cls
echo ========================================
echo   START SERVER
echo ========================================
call start-server.bat
goto MENU

:START_JAVA_CLIENT
cls
echo ========================================
echo   START JAVA CLIENT
echo ========================================
call start-java-client.bat
goto MENU

:START_C_CLIENT
cls
echo ========================================
echo   START C CLIENT
echo ========================================
call start-c-client.bat
goto MENU

:COMPILE_ALL
cls
echo ========================================
echo Compiling all components...
echo ========================================
echo.

echo Compiling Server...
cd server
javac Server.java ClientHandler.java Logger.java
if errorlevel 1 (
    echo ERROR: Server compilation failed!
) else (
    echo Server compiled successfully!
)
cd ..
echo.

echo Compiling Java Client...
cd client-java
javac Client.java
if errorlevel 1 (
    echo ERROR: Java client compilation failed!
) else (
    echo Java client compiled successfully!
)
cd ..
echo.

echo Compiling C Client...
cd client-c
if exist "Makefile" (
    make
) else (
    gcc client.c -o client.exe -lws2_32
)
if errorlevel 1 (
    echo ERROR: C client compilation failed!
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
) else (
    echo No logs found. Server hasn't been started yet.
)
echo.
echo ========================================
pause
goto MENU

:EXIT
echo.
echo Goodbye!
timeout /t 1 >nul
exit /b 0
