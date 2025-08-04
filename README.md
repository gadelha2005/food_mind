# 🍏 FoodMind - API de Gestão Nutricional com Spring Boot e JWT

Este repositório contém uma aplicação **RESTful** desenvolvida com **Spring Boot**, que realiza operações de **gestão nutricional**, integrando **autenticação e autorização com JWT (JSON Web Token)** e **controle de acesso baseado em roles (ADMIN e USER)**.

A aplicação se conecta com a **API USDA** para obtenção automática de dados nutricionais dos alimentos cadastrados.

---

## ✅ Funcionalidades

- Registro e autenticação de usuários com geração de token JWT
- CRUD completo de alimentos e refeições
- Integração com API USDA para dados nutricionais
- Cálculo automático de calorias por refeição
- Controle de acesso por permissões (administração e leitura)

---

## 🔐 Segurança e Controle de Acesso

A autenticação é baseada em **JWT**, com dois perfis de usuário:

- **ADMIN**: possui acesso total aos endpoints (GET, POST, PUT, DELETE)
- **USER**: pode visualizar apenas seus próprios dados

### Endpoints Públicos

- `POST /auth/register`: Cadastro de novo usuário
- `POST /auth/login`: Autenticação e geração de token JWT

### Regras de Autorização

| Endpoint                         | Método | ADMIN | USER |
|----------------------------------|--------|:-----:|:----:|
| `/auth/register`                | POST   | ✅    | ✅   |
| `/auth/login`                   | POST   | ✅    | ✅   |
| `/users`                        | GET    | ✅    | ❌   |
| `/users/me`                     | GET    | ✅    | ✅   |
| `/alimentos`                    | POST   | ✅    | ❌   |
| `/alimentos/deletar/{id}`       | DELETE | ✅    | ❌   |
| `/alimentos/atualizar/{id}`     | PUT    | ✅    | ❌   |
| `/refeicoes`                    | POST   | ✅    | ❌   |
| `/refeicoes/user/{userId}`      | GET    | ✅    | ❌   |
| `/refeicoes/{id}`               | GET    | ✅    | ❌   |
| `/refeicoes/{id}`               | DELETE | ✅    | ❌   |
| `/refeicoes/{id}`               | PUT    | ✅    | ❌   |

> Todos os endpoints protegidos requerem o envio do token JWT no cabeçalho:  
> `Authorization: Bearer <token>`

---

## 🧰 Tecnologias e Ferramentas

- Java 17  
- Spring Boot 3  
- Spring Security  
- JWT (JSON Web Token)  
- Spring Data JPA  
- MySQL  
- WebClient (integração com API USDA)  
- Maven  

---

## ▶️ Como Executar o Projeto

1. Configure o banco de dados MySQL:

```sql
CREATE DATABASE foodmind;
```

2. Clone o repositório:

```bash
git clone https://github.com/gadelha2005/food_mind.git
```

3. Configure o arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/foodmind
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

usda.api.key=sua_chave_usda
jwt.secret=seu_secreto_jwt
```

4. Execute a aplicação:

```bash
./mvnw spring-boot:run
```

> A aplicação estará disponível em: `http://localhost:8080`

---

## 🔄 Fluxo de Autenticação

1. Registre um usuário ADMIN:

```http
POST /auth/register
Content-Type: application/json

{
  "nome": "Admin",
  "email": "admin@foodmind.com",
  "password": "senha123",
  "userRole": "ADMIN"
}
```

2. Faça login para obter o token:

```http
POST /auth/login
Content-Type: application/json

{
  "email": "admin@foodmind.com",
  "password": "senha123"
}
```

3. Use o token nos requests protegidos:

```http
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR...
```

---

## 🧩 Estrutura de Pastas

```
├── config/              # Configurações do Spring
├── controller/          # Controladores REST
├── dto/                 # Data Transfer Objects
├── model/               # Entidades JPA
├── repository/          # Interfaces JPA
├── security/            # Configuração de segurança e JWT
├── service/             # Camada de serviço
├── tests/               # Testes unitários
└── FoodMindApplication.java # Classe principal
```

---

## 📌 Exemplos de Uso

### Criar uma refeição

```http
POST /refeicoes
Content-Type: application/json

{
  "nome": "Café da manhã",
  "horario": "08:00:00",
  "alimentos": [
    {
      "nome": "Bread",
      "gramas": 50,
      "caloriasPor100g": 155
    }
  ]
}
```



---

## 🧑‍💻 Autor

**Pedro Gadelha**  
Desenvolvedor Backend • Estudante de Ciência da Computação  
📧 pgpgadelha123@gmail.com  
🔗 [LinkedIn](https://www.linkedin.com/in/pedro-gadelha-b1a05934a) • [GitHub](https://github.com/gadelha2005)