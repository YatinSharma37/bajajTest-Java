$ErrorActionPreference = "Stop"
$body = @{
    fibonacci = 10
    prime     = @(2, 3, 4, 5, 6)
    lcm       = @(12, 15, 20)
    hcf       = @(12, 15)
    AI        = "What is the capital of India?"
} | ConvertTo-Json

Write-Host "Sending request..."
$response = Invoke-RestMethod -Uri "http://localhost:8080/bfhl" -Method Post -ContentType "application/json" -Body $body
$response | ConvertTo-Json -Depth 5
