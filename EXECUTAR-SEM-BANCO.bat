@echo off
echo ========================================
echo  EXECUTANDO SEM BANCO DE DADOS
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

echo.
echo ========================================
echo  SERVICOS INICIADOS (SEM BANCO)!
echo ========================================
echo.
echo URLs para testar:
echo - Config Service: http://localhost:8888
echo - Greeting Service: http://localhost:8000/greeting
echo - Currency Service: http://localhost:8002/currency-exchange/from/USD/to/EUR
echo.
echo O Product Service (com banco) foi pulado.
echo Para testar o Product Service, configure o PostgreSQL primeiro.
echo.
pause
