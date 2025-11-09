@echo off
echo ========================================
echo Compiling Backup Servlet Application
echo ========================================

REM Create directories
if not exist "WEB-INF\classes" mkdir WEB-INF\classes
if not exist "lib" mkdir lib

REM Check for servlet-api.jar
if not exist "lib\servlet-api.jar" (
    echo.
    echo ERROR: servlet-api.jar not found in lib folder!
    echo.
    echo Please download it from:
    echo https://repo1.maven.org/maven2/javax/servlet/javax.servlet-api/4.0.1/javax.servlet-api-4.0.1.jar
    echo.
    echo Save it as: lib\servlet-api.jar
    echo.
    pause
    exit /b 1
)

REM Compile BackupServlet
echo Compiling BackupServlet.java...
javac -encoding UTF-8 -cp "lib\servlet-api.jar" -d WEB-INF\classes src\BackupServlet.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Compilation failed! Check errors above.
    pause
    exit /b 1
)

echo.
echo ========================================
echo Compilation successful!
echo ========================================
echo.
echo The servlet has been compiled to: WEB-INF\classes\BackupServlet.class
echo.
echo Next steps:
echo 1. Deploy to Tomcat, OR
echo 2. Use run-server.bat (requires Jetty JARs), OR  
echo 3. Follow instructions in QUICK_START.md
echo.

