# Livros API

API REST para gerenciamento de livros desenvolvida com Spring Boot.

## 📋 Sobre o Projeto

API para cadastro e gerenciamento de livros, desenvolvida como projeto de demonstração 
utilizando Spring Boot e boas práticas de arquitetura.

## 🚀 Tecnologias

- **Java 21**
- **Spring Boot 3.5.8**
- **Spring Data JPA**
- **PostgreSQL**
- **Flyway** (Migrations)
- **Lombok**
- **MapStruct**
- **Bean Validation**
- **DynamicReports** (Geração de relatórios dinâmicos)
- **Maven**

## 📦 Pré-requisitos

- JDK 21 ou superior
- Maven 3.6+
- PostgreSQL
- IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code)

### Livros
- `GET /api/livros` - Lista todos os livros
- `GET /api/livros/{id}` - Busca livro por ID
- `POST /api/livros` - Cadastra novo livro
- `PUT /api/livros/{id}` - Atualiza livro existente
- `DELETE /api/livros/{id}` - Remove livro

