# Sistema de Microserviços - Carros

Este projeto contém um sistema completo de microserviços para gerenciamento de marcas de carros e carros, seguindo a arquitetura de microserviços com Spring Boot.

## 🚗 Microserviços Incluídos

### 1. **greeting-service** (Porta 8000)
- Serviço de boas-vindas
- Endpoint: `GET /greeting?name={nome}`

### 2. **config-service** (Porta 8888)
- Servidor de configuração centralizado
- Gerencia configurações de todos os microserviços

### 3. **currency-service** (Porta 8002)
- Serviço de conversão de moedas
- Endpoint: `GET /currency-exchange/from/{from}/to/{to}`

### 4. **product-service** (Porta 8001) ⭐
- **Microserviço principal** para gerenciamento de marcas e carros
- Banco de dados PostgreSQL com JPA
- Controle de versão do banco com Flyway

## 🏗️ Arquitetura do Product-Service

### Entidades
- **CarBrand**: Marca de carros (Toyota, BMW, Mercedes, etc.)
- **Car**: Carros com informações detalhadas

### Camadas
- **Entity**: Mapeamento JPA das entidades
- **Repository**: Interface de acesso aos dados
- **Service**: Lógica de negócio
- **Controller**: Endpoints REST

## 🗄️ Banco de Dados

### Configuração PostgreSQL
- **Desenvolvimento**: `productdb_dev`
- **Produção**: `productdb_prod`

### Migrações Flyway
- `V1__Create_car_brands_table.sql`: Criação da tabela de marcas
- `V2__Create_cars_table.sql`: Criação da tabela de carros

## 🚀 Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.6+
- PostgreSQL 12+

### 1. Configurar PostgreSQL
```sql
-- Criar bancos de dados
CREATE DATABASE productdb_dev;
CREATE DATABASE productdb_prod;
```

### 2. Executar os Microserviços

#### ⚡ **Opção 1: Execução Sem Banco (Recomendado para teste)**
```bash
# Clique duas vezes no arquivo:
EXECUTAR-SEM-BANCO.bat
```
Este script executa apenas:
- ✅ Config Service (porta 8888)
- ✅ Greeting Service (porta 8000) 
- ✅ Currency Service (porta 8002)

#### 🚀 **Opção 2: Execução Completa (Todos os serviços)**
```bash
# Clique duas vezes no arquivo:
EXECUTAR-COMPLETO.bat
```
Este script executa:
- ✅ Config Service (porta 8888)
- ✅ Greeting Service (porta 8000)
- ✅ Currency Service (porta 8002)
- ✅ Product Service (porta 8001) com H2

#### 📋 **Opção 3: Comandos Manuais**
```bash
# Terminal 1 - Config Service (PRIMEIRO!)
cd config-service
mvn spring-boot:run

# Terminal 2 - Greeting Service (aguarde 15 segundos)
cd greeting-service
mvn spring-boot:run

# Terminal 3 - Currency Service (aguarde 10 segundos)
cd currency-service
mvn spring-boot:run

# Terminal 4 - Product Service (aguarde 10 segundos)
cd product-service
mvn spring-boot:run
```

### ⚠️ **IMPORTANTE - Ordem de Inicialização:**
1. **config-service** (porta 8888) - **SEMPRE PRIMEIRO**
2. **greeting-service** (porta 8000)
3. **currency-service** (porta 8002)
4. **product-service** (porta 8001)

### 🎯 **Verificar se está funcionando:**
```bash
# Testar se os serviços estão rodando:
curl http://localhost:8888  # Config Service
curl http://localhost:8000  # Greeting Service
curl http://localhost:8002  # Currency Service
curl http://localhost:8001  # Product Service
```

### 📁 **Scripts Disponíveis:**
- `EXECUTAR-SEM-BANCO.bat` - Executa apenas os serviços básicos (sem banco)
- `EXECUTAR-COMPLETO.bat` - Executa todos os serviços (com Product Service)
- `setup-database.sql` - Script para configurar o PostgreSQL
- `EXECUTAR-SERVICOS.txt` - Instruções detalhadas

## 📋 Endpoints do Product-Service

### Marcas de Carros (`/api/car-brands`)

#### GET Endpoints
- `GET /api/car-brands` - Listar todas as marcas
- `GET /api/car-brands/{id}` - Buscar marca por ID
- `GET /api/car-brands/name/{name}` - Buscar marca por nome
- `GET /api/car-brands/country/{country}` - Buscar marcas por país
- `GET /api/car-brands/founded/{year}` - Buscar marcas por ano de fundação
- `GET /api/car-brands/search?keyword={keyword}` - Buscar por palavra-chave

#### POST/PUT/DELETE Endpoints
- `POST /api/car-brands` - Criar nova marca
- `PUT /api/car-brands/{id}` - Atualizar marca
- `DELETE /api/car-brands/{id}` - Deletar marca

### Carros (`/api/cars`)

#### GET Endpoints
- `GET /api/cars` - Listar todos os carros
- `GET /api/cars/{id}` - Buscar carro por ID
- `GET /api/cars/available` - Listar carros disponíveis
- `GET /api/cars/brand/{brandId}` - Buscar carros por marca
- `GET /api/cars/model/{model}` - Buscar carros por modelo
- `GET /api/cars/year/{year}` - Buscar carros por ano
- `GET /api/cars/color/{color}` - Buscar carros por cor
- `GET /api/cars/price-range?min={min}&max={max}` - Buscar por faixa de preço
- `GET /api/cars/fuel-type/{fuelType}` - Buscar por tipo de combustível
- `GET /api/cars/transmission/{transmission}` - Buscar por transmissão

#### POST/PUT/DELETE Endpoints
- `POST /api/cars` - Criar novo carro
- `PUT /api/cars/{id}` - Atualizar carro
- `DELETE /api/cars/{id}` - Deletar carro
- `PATCH /api/cars/{id}/toggle-availability` - Alterar disponibilidade

## 🧪 Dados de Exemplo

O sistema já vem com dados de exemplo incluídos:

### Marcas
- Toyota (Japão, 1937)
- BMW (Alemanha, 1916)
- Mercedes-Benz (Alemanha, 1926)
- Ford (EUA, 1903)
- Volkswagen (Alemanha, 1937)
- Honda (Japão, 1948)
- Nissan (Japão, 1933)
- Audi (Alemanha, 1909)

### Carros
- Toyota Camry, Corolla, RAV4
- BMW 3 Series, X5
- Mercedes C-Class, E-Class
- Ford F-150, Mustang
- Volkswagen Golf

## 🔧 Configurações

### Profiles
- `default`: Configurações padrão
- `dev`: Desenvolvimento (banco productdb_dev)
- `prod`: Produção (banco productdb_prod)

### Exemplo de uso com profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## 📁 Estrutura do Projeto

```
├── greeting-service/          # Serviço de boas-vindas
├── config-service/           # Servidor de configuração
├── currency-service/         # Serviço de conversão de moedas
├── product-service/          # Serviço principal de carros
│   ├── src/main/java/
│   │   └── com/example/productservice/
│   │       ├── entity/       # Entidades JPA
│   │       ├── repository/   # Repositórios
│   │       ├── service/      # Lógica de negócio
│   │       └── controller/   # Controladores REST
│   └── src/main/resources/
│       ├── db/migration/     # Migrações Flyway
│       └── application*.yml  # Configurações
├── EXECUTAR-SEM-BANCO.bat   # Script para executar sem banco de dados
├── EXECUTAR-COMPLETO.bat    # Script para executar todos os serviços
├── setup-database.sql       # Script para configurar PostgreSQL
├── EXECUTAR-SERVICOS.txt    # Instruções detalhadas
└── README.md
```

## 🎯 Funcionalidades Principais

- ✅ CRUD completo para marcas e carros
- ✅ Busca avançada com filtros
- ✅ Relacionamento JPA entre entidades
- ✅ Controle de versão do banco com Flyway
- ✅ Configuração centralizada
- ✅ Arquitetura de microserviços
- ✅ Dados de exemplo pré-carregados
- ✅ Validações e tratamento de erros
- ✅ Endpoints RESTful bem estruturados

## 🔍 Testando os Endpoints

### Exemplos de uso:

```bash
# Listar todas as marcas
curl http://localhost:8001/api/car-brands

# Buscar carros da Toyota
curl http://localhost:8001/api/cars/brand/1

# Buscar carros disponíveis
curl http://localhost:8001/api/cars/available

# Buscar carros por faixa de preço
curl "http://localhost:8001/api/cars/price-range?min=20000&max=40000"

# Criar nova marca
curl -X POST http://localhost:8001/api/car-brands \
  -H "Content-Type: application/json" \
  -d '{"name":"Tesla","country":"United States","foundedYear":2003,"description":"Electric vehicle manufacturer"}'
```

## 🎓 Tecnologias Utilizadas

- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL**
- **Flyway**
- **Spring Cloud Config**
- **Maven**
- **Java 17**

Este projeto demonstra uma implementação completa de microserviços seguindo as melhores práticas de desenvolvimento com Spring Boot!
