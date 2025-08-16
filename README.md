# 🚀 Fórum Hub - Alura Challenge

API REST desenvolvida no **Challenge Back-End da Alura + Oracle Next Education (ONE)**.  
O objetivo do projeto é implementar o back-end de um fórum de discussão com autenticação segura e CRUD de tópicos.

---

## 📖 Funcionalidades

- 🔐 **Autenticação JWT** (stateless, login e proteção de rotas).  
- 👤 **Controle de acesso**: apenas usuários autenticados acessam os endpoints.  
- 📝 **CRUD de Tópicos**:
  - Criar novos tópicos.
  - Listar todos ou buscar por ID.
  - Atualizar tópicos existentes.
  - Excluir tópicos.  

---

## 🛠️ Tecnologias

- Java 21  
- Spring Boot 3  
- Spring Security  
- JPA / Hibernate  
- Maven  
- Lombok  
- MySQL  
- JWT  

---

## ▶️ Como Rodar o Projeto

**Pré-requisitos:**
- Java 21+
- Maven
- Git
- Banco de dados MySQL

**Passos:**
```bash
# Clonar o repositório
git clone https://github.com/marcioluca/Challenge-alura-forum-hub.git

# Acessar a pasta do projeto
cd Challenge-alura-forum-hub

# Configurar credenciais do banco em src/main/resources/application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

# Rodar a aplicação
mvn spring-boot:run
