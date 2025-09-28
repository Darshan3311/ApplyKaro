# PowerShell script to start ApplyKaro with Docker
Write-Host "Starting ApplyKaro application with Docker..." -ForegroundColor Green
Write-Host ""
Write-Host "Building and starting all services..." -ForegroundColor Yellow
docker-compose up --build

Write-Host ""
Write-Host "Application will be available at:" -ForegroundColor Cyan
Write-Host "Backend: http://localhost:7070" -ForegroundColor White
Write-Host "Frontend: http://localhost:3000" -ForegroundColor White
Write-Host "Swagger UI: http://localhost:7070/swagger-ui/index.html" -ForegroundColor White
Write-Host ""
Read-Host "Press Enter to continue"
