$ErrorActionPreference = "Continue"
Set-Location $PSScriptRoot
$env:NEXT_PUBLIC_API_URL = "http://localhost:8080"
corepack pnpm --filter @marketpulse/web dev *> "$PSScriptRoot\web.log"
