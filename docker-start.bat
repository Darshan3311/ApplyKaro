@echo off
echo Starting ApplyKaro application with Docker...
echo.
echo Building and starting all services...
docker-compose up --build

echo.
echo Application will be available at:
echo Backend: http://localhost:7070
echo Frontend: http://localhost:3000
echo Swagger UI: http://localhost:7070/swagger-ui/index.html
echo.
pause
