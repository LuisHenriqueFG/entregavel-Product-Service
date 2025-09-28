@echo off
echo Iniciando Sistema de Microservicos - Carros
echo ==========================================

echo.
echo 1. Iniciando Config Service (porta 8888)...
start "Config Service" cmd /k "cd config-service && mvn spring-boot:run"

timeout /t 10 /nobreak >nul

echo.
echo 2. Iniciando Greeting Service (porta 8000)...
start "Greeting Service" cmd /k "cd greeting-service && mvn spring-boot:run"

timeout /t 5 /nobreak >nul

echo.
echo 3. Iniciando Currency Service (porta 8002)...
start "Currency Service" cmd /k "cd currency-service && mvn spring-boot:run"

timeout /t 5 /nobreak >nul

echo.
echo 4. Iniciando Product Service (porta 8001)...
start "Product Service" cmd /k "cd product-service && mvn spring-boot:run"

echo.
echo ==========================================
echo Todos os servicos foram iniciados!
echo.
echo URLs dos servicos:
echo - Config Service: http://localhost:8888
echo - Greeting Service: http://localhost:8000
echo - Currency Service: http://localhost:8002
echo - Product Service: http://localhost:8001
echo.
echo Acesse http://localhost:8001/api/car-brands para ver as marcas de carros
echo.
pause
