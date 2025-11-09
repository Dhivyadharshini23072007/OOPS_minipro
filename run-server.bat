@echo off
echo ========================================
echo Starting Backup Servlet Server
echo ========================================

REM Check if classes are compiled
if not exist "WEB-INF\classes\BackupServlet.class" (
    echo.
    echo ERROR: BackupServlet.class not found!
    echo Please run compile.bat first.
    echo.
    pause
    exit /b 1
)

REM Check for Jetty JARs (optional - for embedded server)
if not exist "lib\jetty-server-*.jar" (
    echo.
    echo Note: Embedded Jetty server not available.
    echo.
    echo You have two options:
    echo 1. Install Apache Tomcat and deploy there (see QUICK_START.md)
    echo 2. Download Jetty JARs for embedded server
    echo.
    echo For embedded server, download these JARs to lib folder:
    echo - jetty-server.jar
    echo - jetty-webapp.jar  
    echo - jetty-util.jar
    echo - servlet-api.jar (already downloaded)
    echo.
    echo Then run: java -cp "lib\*;WEB-INF\classes" ServerLauncher
    echo.
    pause
    exit /b 1
)

REM Run embedded server
echo Starting embedded server on http://localhost:8080
echo Press Ctrl+C to stop
echo.
java -cp "lib\*;WEB-INF\classes" ServerLauncher

pause

