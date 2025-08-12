
# API Forum Hub

Este projeto consiste em uma API robusta para gerenciamento de perfis, cursos, tópicos, respostas e usuários. Desenvolvida durante o Desafio de Codificação do programa Oracle Next Education (ONE), ela oferece funcionalidades completas de criação, leitura, atualização e exclusão (CRUD), além de autenticação baseada em JWT (JSON Web Token) e suporte para paginação nas listagens.

## Tecnologias Utilizadas

- Java 17+
- Spring Boot (com Spring Security e Spring JPA)
- MySQL para banco de dados, com migrações controladas via FlywayDB
- Documentação automática por Swagger/OpenAPI
- Autenticação com JWT

## Configuração e Execução

### Requisitos

- Java 17 ou superior
- Maven instalado
- MySQL disponível

### Passos para iniciar

1. Clone o repositório:

```bash
git clone https://github.com/jjsetech/forum-hub.git
cd forum-hub
```

2. Configure o banco de dados no MySQL.

3. Ajuste as credenciais no arquivo `application.properties` ou use variáveis de ambiente:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/seu_banco
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

ou

```properties
spring.datasource.url=${DATABASE_URL}
spring.datasource.username=${DATABASE_USER}
spring.datasource.password=${DATABASE_PASSWORD}
```

4. Defina a chave secreta para o JWT em `application.properties` ou variáveis de ambiente:

```properties
api.security.token.secret=${SecretKey}
```

5. Acesse a documentação Swagger no navegador via:

```
http://localhost:8080/swagger-ui.html
```

6. Para iniciar o sistema com o usuário administrador, faça uma requisição POST para `/login` com o seguinte corpo JSON:

```json
{
  "login": "admin@admin.com",
  "senha": "admin"
}
```

## Endpoints Principais

### Autenticação

- **POST** `/login`  
  Faz a autenticação e retorna um token JWT para uso nas demais chamadas.

  - Exemplo de corpo da requisição:

  ```json
  {
    "login": "string",
    "senha": "string"
  }
  ```

### Usuários

- **GET** `/usuarios`  
  Lista todos os usuários cadastrados, com suporte opcional a paginação e ordenação.

- **POST** `/usuarios`  
  Cadastra um novo usuário.

  ```json
  {
    "nome": "string",
    "email": "string",
    "senha": "string",
    "perfis": [
      {
        "perfil": "string"
      }
    ]
  }
  ```

- **PUT** `/usuarios`  
  Atualiza informações de um usuário existente.

  ```json
  {
    "id": 1,
    "nome": "string",
    "email": "string",
    "senha": "string"
  }
  ```

- **GET** `/usuarios/{id}`  
  Obtém dados de um usuário específico pelo seu identificador.

- **GET** `/usuarios/todos`  
  Lista todos os usuários com paginação e filtros.

### Tópicos

- **GET** `/topicos`  
  Recupera uma lista de tópicos, podendo filtrar, ordenar e paginar.

- **POST** `/topicos`  
  Cria um novo tópico.

  ```json
  {
    "titulo": "string",
    "mensagem": "string",
    "cursoId": 1,
    "autorId": 1
  }
  ```

- **PUT** `/topicos`  
  Atualiza dados de um tópico existente.

  ```json
  {
    "id": 1,
    "titulo": "string",
    "mensagem": "string",
    "cursoId": 1,
    "autorId": 1
  }
  ```

- **GET** `/topicos/{id}`  
  Busca detalhes de um tópico pelo ID.

- **DELETE** `/topicos/{id}`  
  Remove um tópico pelo seu identificador.

### Respostas

- **GET** `/respostas`  
  Lista as respostas, com possibilidade de paginação.

- **POST** `/respostas`  
  Adiciona uma resposta a um tópico.

  ```json
  {
    "mensagem": "string",
    "topico_id": 1,
    "autor_id": 1
  }
  ```

- **PUT** `/respostas`  
  Atualiza uma resposta existente.

  ```json
  {
    "id": 1,
    "mensagem": "string",
    "solucao": true
  }
  ```

- **GET** `/respostas/{id}`  
  Retorna os detalhes de uma resposta pelo seu ID.

- **DELETE** `/respostas/{id}`  
  Exclui uma resposta com base no ID.

### Cursos

- **GET** `/cursos`  
  Lista os cursos disponíveis, com suporte para paginação.

- **POST** `/cursos`  
  Adiciona um novo curso.

  ```json
  {
    "nome": "string",
    "categoria": "string"
  }
  ```

### Perfis

- **GET** `/perfis`  
  Recupera todos os perfis registrados no sistema.

---

## Segurança

Os endpoints relacionados a login, listagem e consulta de tópicos e respostas são públicos. Os demais estão protegidos e exigem autenticação via token JWT. Após o login, inclua o token no cabeçalho das requisições seguintes assim:

```
Authorization: Bearer {token}
```

Os tokens possuem validade limitada e devem ser renovados quando expirarem.

---

