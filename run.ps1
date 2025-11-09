Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Starting Backup Servlet Application" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Compile SimpleServer
Write-Host "Compiling SimpleServer.java..." -ForegroundColor Yellow
javac -encoding UTF-8 src\SimpleServer.java

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "Compilation failed!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "Compilation successful!" -ForegroundColor Green
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Starting Server..." -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Server will start at: http://localhost:8080" -ForegroundColor Green
Write-Host "Open this URL in your browser" -ForegroundColor Yellow
Write-Host "Press Ctrl+C to stop the server" -ForegroundColor Yellow
Write-Host ""

# Run the server
java -cp src SimpleServer

