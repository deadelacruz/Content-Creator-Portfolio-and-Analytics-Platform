# PowerShell script to build the Next.js project
# This script handles the path with & character correctly

$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptPath

Write-Host "Building Next.js project in: $scriptPath" -ForegroundColor Green
npm run build

