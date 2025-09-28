#!/bin/bash

echo "Iniciando Sistema de Microserviços - Carros"
echo "=========================================="

echo ""
echo "1. Iniciando Config Service (porta 8888)..."
gnome-terminal -- bash -c "cd config-service && mvn spring-boot:run; exec bash"

sleep 10

echo ""
echo "2. Iniciando Greeting Service (porta 8000)..."
gnome-terminal -- bash -c "cd greeting-service && mvn spring-boot:run; exec bash"

sleep 5

echo ""
echo "3. Iniciando Currency Service (porta 8002)..."
gnome-terminal -- bash -c "cd currency-service && mvn spring-boot:run; exec bash"

sleep 5

echo ""
echo "4. Iniciando Product Service (porta 8001)..."
gnome-terminal -- bash -c "cd product-service && mvn spring-boot:run; exec bash"

echo ""
echo "=========================================="
echo "Todos os serviços foram iniciados!"
echo ""
echo "URLs dos serviços:"
echo "- Config Service: http://localhost:8888"
echo "- Greeting Service: http://localhost:8000"
echo "- Currency Service: http://localhost:8002"
echo "- Product Service: http://localhost:8001"
echo ""
echo "Acesse http://localhost:8001/api/car-brands para ver as marcas de carros"
echo ""
