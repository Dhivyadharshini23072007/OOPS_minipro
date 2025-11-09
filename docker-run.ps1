Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Docker Backup Utility - Quick Start" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Create data directories if they don't exist
if (-not (Test-Path "data\source")) {
    New-Item -ItemType Directory -Path "data\source" -Force | Out-Null
    Write-Host "Created data\source directory" -ForegroundColor Green
}

if (-not (Test-Path "data\backup")) {
    New-Item -ItemType Directory -Path "data\backup" -Force | Out-Null
    Write-Host "Created data\backup directory" -ForegroundColor Green
}

Write-Host ""
Write-Host "Building Docker image..." -ForegroundColor Yellow
docker-compose build

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "Docker build failed!" -ForegroundColor Red
    Write-Host "Make sure Docker is installed and running." -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "Starting Docker container..." -ForegroundColor Yellow
docker-compose up -d

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "Failed to start container!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "Container started successfully!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "Application is running at: http://localhost:8080" -ForegroundColor Cyan
Write-Host ""
Write-Host "Useful commands:" -ForegroundColor Yellow
Write-Host "  View logs:    docker-compose logs -f" -ForegroundColor White
Write-Host "  Stop:         docker-compose down" -ForegroundColor White
Write-Host "  Restart:      docker-compose restart" -ForegroundColor White
Write-Host ""
Write-Host "To view logs, run: docker-compose logs -f" -ForegroundColor Yellow
Write-Host ""

