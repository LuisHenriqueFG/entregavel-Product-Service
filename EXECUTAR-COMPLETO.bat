@echo off
echo ========================================
echo  EXECUTANDO TODOS OS MICROSERVICOS
echo ========================================
echo.

echo 1. Iniciando Config Service (porta 8888)...
start "Config Service" cmd /k "cd config-service && mvn spring-boot:run"

echo Aguardando 20 segundos para Config Service carregar...
timeout /t 20 /nobreak >nul

echo.
echo 2. Iniciando Greeting Service (porta 8000)...
start "Greeting Service" cmd /k "cd greeting-service && mvn spring-boot:run"

echo Aguardando 10 segundos...
timeout /t 10 /nobreak >nul

echo.
echo 3. Iniciando Currency Service (porta 8002)...
start "Currency Service" cmd /k "cd currency-service && mvn spring-boot:run"

echo Aguardando 10 segundos...
timeout /t 10 /nobreak >nul

echo.
echo 4. Iniciando Product Service (porta 8001)...
start "Product Service" cmd /k "cd product-service && mvn spring-boot:run -Dspring-boot.run.profiles=test"

echo.
echo ========================================
echo  TODOS OS SERVICOS INICIADOS!
echo ========================================
echo.
echo URLs para testar:
echo - Config Service: http://localhost:8888
echo - Greeting Service: http://localhost:8000/greeting
echo - Currency Service: http://localhost:8002/currency-exchange/from/USD/to/EUR
echo - Product Service: http://localhost:8001/api/car-brands
echo.
echo H2 Console (banco em memoria): http://localhost:8001/h2-console
echo JDBC URL: jdbc:h2:mem:testdb
echo Usuario: sa
echo Senha: password
echo.
pause
