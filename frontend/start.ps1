# PowerShell script to start the production server
# This script handles the path with & character correctly

$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptPath

Write-Host "Starting Next.js production server in: $scriptPath" -ForegroundColor Green

# Check if .next directory exists
if (-not (Test-Path ".next")) {
    Write-Host "Error: .next directory not found. Please run 'npm run build' first." -ForegroundColor Red
    Write-Host "Building the project now..." -ForegroundColor Yellow
    npm run build
}

npm start

