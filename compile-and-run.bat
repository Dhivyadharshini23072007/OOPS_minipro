@echo off
echo ========================================
echo Compiling Backup Servlet Application
echo ========================================

REM Create classes directory
if not exist "WEB-INF\classes" mkdir WEB-INF\classes

REM Check if servlet-api.jar exists, if not, download it
if not exist "lib\servlet-api.jar" (
    echo servlet-api.jar not found. Creating lib directory...
    if not exist "lib" mkdir lib
    echo.
    echo Please download servlet-api.jar manually or install Maven/Tomcat
    echo You can download it from: https://mvnrepository.com/artifact/javax.servlet/javax.servlet-api
    echo.
    pause
    exit /b 1
)

REM Compile BackupServlet
echo Compiling BackupServlet.java...
javac -cp "lib\servlet-api.jar" -d WEB-INF\classes src\BackupServlet.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.
echo ========================================
echo To run the application, you need to:
echo 1. Install Apache Tomcat
echo 2. Copy this folder to Tomcat's webapps directory
echo 3. Start Tomcat
echo 4. Access: http://localhost:8080/VS Code/index.html
echo ========================================
echo.
pause

