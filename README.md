# libraryapi

API REST para gerenciamento de uma biblioteca, com cadastro de autores e livros. Projeto de estudo feito com Spring Boot e PostgreSQL.

> **Em desenvolvimento:** os endpoints de autores já existem. Livros têm entidade e repositório, mas ainda não têm endpoints.

## Funcionalidades

- Cadastro, busca, atualização e exclusão de autores
- Pesquisa de autores por nome e/ou nacionalidade
- Validação dos campos no cadastro, com resposta de erro padronizada
- Bloqueio de autor duplicado (mesmo nome, nacionalidade e data de nascimento)
- Bloqueio da exclusão de autor que possui livros
- Preenchimento automático das datas de cadastro e atualização do autor (JPA Auditing)

## Tecnologias

- Java 25
- Spring Boot 4.2.1 (Web MVC, Data JPA, Validation)
- PostgreSQL
- HikariCP
- Lombok
- Maven
- Docker

## Como rodar

### Pré-requisitos

- JDK 25
- Docker
- Git

### 1. Clonar o repositório

```bash
git clone https://github.com/guiguilima796-eng/libraryapi.git
cd libraryapi
```

### 2. Subir o banco de dados

```bash
docker network create library-network

docker run --name librarydb -p 5434:5432 \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=library \
  --network library-network -d postgres:18.6-alpine
```

A aplicação se conecta na porta **5434** da sua máquina.

Opcionalmente, suba o pgAdmin:

```bash
docker run --name pgadmin4 -p 15432:80 \
  -e PGADMIN_DEFAULT_EMAIL=admin@admin.com \
  -e PGADMIN_DEFAULT_PASSWORD=admin \
  --network library-network -d dpage/pgadmin4
```

Acesse `http://localhost:15432` e registre o servidor com host `librarydb`, porta `5432`, usuário e senha `postgres`.

### 3. Criar as tabelas

O Hibernate não cria as tabelas (`ddl-auto: none`). Abra o terminal do banco:

```bash
docker exec -it librarydb psql -U postgres -d library
```

E execute:

```sql
CREATE TABLE autor (
    id               uuid         NOT NULL PRIMARY KEY,
    nome             varchar(100) NOT NULL,
    data_nascimento  date         NOT NULL,
    nacionalidade    varchar(50)  NOT NULL,
    data_cadastro    timestamp,
    data_atualizacao timestamp,
    id_usuario       uuid
);

CREATE TABLE livro (
    id               uuid          NOT NULL PRIMARY KEY,
    isbn             varchar(20)   NOT NULL,
    titulo           varchar(100)  NOT NULL,
    data_publicacao  date          NOT NULL,
    genero           varchar(30)   NOT NULL,
    preco            numeric(18,2) NOT NULL,
    data_cadastro    timestamp,
    data_atualizacao timestamp,
    id_usuario       uuid,
    id_autor         uuid          NOT NULL REFERENCES autor (id),
    CONSTRAINT chk_genero CHECK (genero IN
        ('FICCAO', 'FANTASIA', 'MISTERIO', 'ROMANCE', 'BIOGRAFIA', 'CIENCIA'))
);
```

### 4. Iniciar a aplicação

```bash
./mvnw spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

O usuário e a senha do banco podem ser alterados pelas variáveis de ambiente `DB_USERNAME` e `DB_PASSWORD` (padrão: `postgres`).

## Endpoints

| Método | Rota | Descrição | Respostas |
|---|---|---|---|
| `POST` | `/autores` | Cadastra um autor | `201`, `409`, `422` |
| `GET` | `/autores?nome=&nacionalidade=` | Lista autores, com filtros opcionais | `200` |
| `GET` | `/autores/{id}` | Busca um autor pelo ID | `200`, `404` |
| `PUT` | `/autores/{id}` | Atualiza um autor | `204`, `404`, `409` |
| `DELETE` | `/autores/{id}` | Exclui um autor | `204`, `400`, `404` |

Os filtros exigem o valor exato, inclusive maiúsculas e minúsculas.

### Exemplo de cadastro

```bash
curl -i -X POST http://localhost:8080/autores \
  -H "Content-Type: application/json" \
  -d '{
        "nome": "Machado de Assis",
        "dataNascimento": "1839-06-21",
        "nacionalidade": "Brasileiro"
      }'
```

A resposta é `201 Created`, com o endereço do novo autor no cabeçalho `Location`.

### Exemplo de erro de validação (`422`)

```json
{
  "status": 422,
  "mensagem": "Dados inválidos",
  "erros": [
    { "campo": "nome", "erro": "O campo nome é obrigatório" }
  ]
}
```

## Estrutura do projeto

```
src/main/java/io/github/guigol/libraryapi
├── Config/        # configuração do DataSource (HikariCP)
├── controller/    # endpoints REST, DTOs e tratamento de erros
├── exceptions/    # exceções de negócio
├── model/         # entidades JPA (Autor e Livro)
├── repository/    # repositórios Spring Data JPA
├── service/       # regras de negócio e transações
└── validator/     # validação de autor duplicado
```

## Testes

Os testes são experimentos de estudo (repositórios e transações) que rodam no banco configurado, não em um banco isolado:

- alguns apagam ou alteram registros;
- alguns dependem de IDs fixos, que não existem em um banco novo;
- alguns falham de propósito ou por demonstrarem um cenário de erro, como o rollback de transação.

Por isso, não rode `./mvnw test` em um banco com dados importantes. Para gerar o pacote sem executar os testes:

```bash
./mvnw package -DskipTests
```
