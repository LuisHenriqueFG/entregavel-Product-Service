-- Script para configurar os bancos de dados PostgreSQL
-- Execute este script como usuário postgres ou com privilégios de superusuário

-- Criar usuário se não existir
-- CREATE USER postgres WITH PASSWORD 'postgres';

-- Criar bancos de dados para desenvolvimento e produção
CREATE DATABASE productdb_dev;
CREATE DATABASE productdb_prod;

-- Conceder privilégios ao usuário postgres
GRANT ALL PRIVILEGES ON DATABASE productdb_dev TO postgres;
GRANT ALL PRIVILEGES ON DATABASE productdb_prod TO postgres;

-- Conectar ao banco de desenvolvimento e configurar esquema
\c productdb_dev;

-- Criar esquema se necessário
CREATE SCHEMA IF NOT EXISTS public;

-- Conceder privilégios no esquema
GRANT ALL ON SCHEMA public TO postgres;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO postgres;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO postgres;

-- Conectar ao banco de produção e configurar esquema
\c productdb_prod;

-- Criar esquema se necessário
CREATE SCHEMA IF NOT EXISTS public;

-- Conceder privilégios no esquema
GRANT ALL ON SCHEMA public TO postgres;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO postgres;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO postgres;

-- Voltar para o banco padrão
\c postgres;

-- Mostrar informações dos bancos criados
SELECT datname, datowner, encoding, datcollate, datctype 
FROM pg_database 
WHERE datname IN ('productdb_dev', 'productdb_prod');
