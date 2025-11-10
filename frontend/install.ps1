# PowerShell script to install npm dependencies
# This script handles the path with & character correctly

$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptPath

Write-Host "Installing npm dependencies in: $scriptPath" -ForegroundColor Green
npm install

