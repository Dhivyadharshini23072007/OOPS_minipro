@echo off
echo ========================================
echo Docker Backup Utility - Quick Start
echo ========================================
echo.

REM Create data directories if they don't exist
if not exist "data\source" mkdir data\source
if not exist "data\backup" mkdir data\backup

echo.
echo Building Docker image...
docker-compose build

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Docker build failed!
    echo Make sure Docker is installed and running.
    pause
    exit /b 1
)

echo.
echo Starting Docker container...
docker-compose up -d

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Failed to start container!
    pause
    exit /b 1
)

echo.
echo ========================================
echo Container started successfully!
echo ========================================
echo.
echo Application is running at: http://localhost:8080
echo.
echo Useful commands:
echo   View logs:    docker-compose logs -f
echo   Stop:         docker-compose down
echo   Restart:      docker-compose restart
echo.
pause

