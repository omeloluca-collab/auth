# API de autenticação simples com Spring Boot

Projeto de prática com:
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL

## Funcionalidades
- Login com usuário e senha enviados no corpo da requisição
- Busca do usuário no banco de dados
- Retorno de erro se o usuário não existir
- Retorno de erro se a senha estiver incorreta
- Endpoint protegido acessível apenas após autenticação

## Endpoints
- POST /auth/login
- GET /seguro

## Usuário inicial
- username: admin
- password: 123456