CREATE DATABASE IF NOT EXISTS authdb;
USE authdb;

-- Não é obrigatório usar esse arquivo, porque o Spring cria a tabela automaticamente.
-- Esse arquivo está aqui apenas como referência.

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL
);
