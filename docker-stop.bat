@echo off
echo Stopping ApplyKaro Docker containers...
docker-compose down

echo.
echo Cleaning up Docker images and volumes...
docker system prune -f

echo.
echo All containers stopped and cleaned up!
pause
