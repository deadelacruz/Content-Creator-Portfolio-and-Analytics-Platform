# PowerShell script to start the development server
# This script handles the path with & character correctly

$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptPath

Write-Host "Starting Next.js development server in: $scriptPath" -ForegroundColor Green
npm run dev

