@echo off
echo ========================================
echo Starting Backup Servlet Application
echo ========================================
echo.

REM Compile SimpleServer
echo Compiling SimpleServer.java...
javac -encoding UTF-8 src\SimpleServer.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo ========================================
echo Starting Server...
echo ========================================
echo.
echo Server will start at: http://localhost:8080
echo Open this URL in your browser
echo Press Ctrl+C to stop the server
echo.

REM Run the server
java -cp src SimpleServer

pause

