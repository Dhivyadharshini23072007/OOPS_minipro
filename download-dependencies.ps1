# PowerShell script to download required dependencies
Write-Host "========================================"
Write-Host "Downloading Required Dependencies"
Write-Host "========================================"
Write-Host ""

# Create lib directory if it doesn't exist
if (-not (Test-Path "lib")) {
    New-Item -ItemType Directory -Path "lib" | Out-Null
    Write-Host "Created lib directory"
}

# Function to download file
function Download-File {
    param(
        [string]$Url,
        [string]$OutputPath
    )
    
    try {
        Write-Host "Downloading: $OutputPath" -ForegroundColor Yellow
        Invoke-WebRequest -Uri $Url -OutFile $OutputPath -UseBasicParsing
        Write-Host "✓ Downloaded: $OutputPath" -ForegroundColor Green
        return $true
    }
    catch {
        Write-Host "✗ Failed to download: $OutputPath" -ForegroundColor Red
        Write-Host "  Error: $_" -ForegroundColor Red
        return $false
    }
}

# Download Servlet API
$servletApiUrl = "https://repo1.maven.org/maven2/javax/servlet/javax.servlet-api/4.0.1/javax.servlet-api-4.0.1.jar"
$servletApiPath = "lib\servlet-api.jar"
if (-not (Test-Path $servletApiPath)) {
    Download-File -Url $servletApiUrl -OutputPath $servletApiPath
} else {
    Write-Host "✓ servlet-api.jar already exists" -ForegroundColor Green
}

Write-Host ""
Write-Host "========================================"
Write-Host "Download Complete!"
Write-Host "========================================"
Write-Host ""
Write-Host "You can now run: compile.bat" -ForegroundColor Cyan
Write-Host ""

