# Livros API

API REST simples para cadastro de livros (CRUD), desenvolvida com **Spring Boot**, **Spring Data JPA** e **MySQL**.

> **Aviso:** o código deste projeto foi desenvolvido **sem auxílio de Inteligência Artificial**, com **propósitos educacionais**, como exercício de aprendizado de Java e Spring Boot.

---

## Tecnologias

- Java 21
- Spring Boot 4.1.1 (Web MVC + Data JPA)
- MySQL (driver `mysql-connector-j`)
- Lombok
- Springdoc OpenAPI (Swagger UI)
- Gradle (Kotlin DSL) com Gradle Wrapper

## Estrutura do projeto

```
src/main/java/dev/fadinha/livros
├── LivrosApplication.java      # Classe principal (inicia a aplicação)
├── controller/
│   └── LivroController.java    # Endpoints REST
├── entity/
│   └── Livro.java              # Entidade JPA (tabela "livro")
├── repository/
│   └── LivroRepository.java    # Acesso ao banco via JpaRepository
└── service/
    └── LivroService.java       # Regras de negócio
```

A aplicação segue a arquitetura em camadas: **Controller → Service → Repository → Banco de dados**.

### Entidade `Livro`

| Campo           | Tipo     | Observação                         |
|-----------------|----------|------------------------------------|
| `id`            | `Long`   | Chave primária, gerada pelo banco  |
| `titulo`        | `String` | Obrigatório                        |
| `numeroPaginas` | `int`    |                                    |
| `genero`        | `String` |                                    |

## Endpoints

Base: `http://localhost:9000/livros`

| Método   | Rota                  | Descrição                                   | Respostas                |
|----------|-----------------------|---------------------------------------------|--------------------------|
| `GET`    | `/teste`              | Verifica se a API está respondendo          | `200`                    |
| `GET`    | `/buscar-todos`       | Lista todos os livros                       | `200`                    |
| `GET`    | `/buscar?id={id}`     | Busca um livro pelo id                      | `200`, `404`             |
| `POST`   | `/salvar`             | Cadastra um novo livro (sem enviar `id`)    | `200`, `400` se tiver id |
| `PUT`    | `/alterar?id={id}`    | Altera um livro existente                   | `200`, `404`             |
| `DELETE` | `/deletar?id={id}`    | Remove um livro                             | `200`, `404`             |

### Exemplo de corpo (POST / PUT)

```json
{
  "titulo": "Dom Casmurro",
  "numeroPaginas": 256,
  "genero": "Romance"
}
```

### Exemplos com `curl`

```bash
# Cadastrar
curl -X POST http://localhost:9000/livros/salvar \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Dom Casmurro","numeroPaginas":256,"genero":"Romance"}'

# Listar todos
curl http://localhost:9000/livros/buscar-todos

# Buscar por id
curl "http://localhost:9000/livros/buscar?id=1"

# Alterar
curl -X PUT "http://localhost:9000/livros/alterar?id=1" \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Dom Casmurro","numeroPaginas":300,"genero":"Romance"}'

# Deletar
curl -X DELETE "http://localhost:9000/livros/deletar?id=1"
```

O CORS está liberado para qualquer origem (`@CrossOrigin(origins = "*")`), permitindo o consumo por um front-end local.

## Como subir o projeto

### 1. Pré-requisitos

- **JDK 21** instalado
- **MySQL** rodando em `localhost:3306`
- (Opcional) IntelliJ IDEA ou outra IDE com suporte a Gradle

Não é necessário instalar o Gradle: o projeto já inclui o Gradle Wrapper (`gradlew` / `gradlew.bat`).

### 2. Criar o banco de dados

Conecte no MySQL e crie o schema usado pela aplicação:

```sql
CREATE DATABASE `livros-sb`;
```

A tabela `livro` é criada/atualizada automaticamente pelo Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

> Se preferir rodar o MySQL com Docker:
>
> ```bash
> docker run -d --name mysql-livros -p 3306:3306 \
>   -e MYSQL_ROOT_PASSWORD=root \
>   -e MYSQL_DATABASE=livros-sb \
>   mysql:8
> ```

### 3. Configurar as variáveis de ambiente

As credenciais do banco **não ficam no código**; são lidas das variáveis de ambiente `MYSQL_USER` e `MYSQL_PASSWORD`.

**Linux / macOS / Git Bash:**

```bash
export MYSQL_USER=root
export MYSQL_PASSWORD=sua_senha
```

**Windows (PowerShell):**

```powershell
$env:MYSQL_USER = "root"
$env:MYSQL_PASSWORD = "sua_senha"
```

**IntelliJ IDEA:** em *Run → Edit Configurations → Environment variables*, adicione
`MYSQL_USER=root;MYSQL_PASSWORD=sua_senha`.

### 4. Executar a aplicação

**Linux / macOS / Git Bash:**

```bash
./gradlew bootRun
```

**Windows (PowerShell / CMD):**

```powershell
.\gradlew.bat bootRun
```

Ou, pela IDE, execute a classe `LivrosApplication`.

A aplicação sobe na porta **9000**. Para testar:

```bash
curl http://localhost:9000/livros/teste
# Respondendo aqui
```

### 5. Documentação (Swagger)

Com a aplicação rodando, acesse:

- Swagger UI: http://localhost:9000/swagger-ui.html
- OpenAPI JSON: http://localhost:9000/v3/api-docs

### Gerar o `.jar`

```bash
./gradlew build
java -jar build/libs/livros-0.0.1-SNAPSHOT.jar
```

> Lembre-se de definir `MYSQL_USER` e `MYSQL_PASSWORD` também ao executar o `.jar`.

## Configurações principais (`application.properties`)

| Propriedade                     | Valor                                      |
|---------------------------------|--------------------------------------------|
| `server.port`                   | `9000`                                     |
| `spring.datasource.url`         | `jdbc:mysql://localhost:3306/livros-sb`    |
| `spring.jpa.hibernate.ddl-auto` | `update`                                   |
| `spring.jpa.show-sql`           | `true` (exibe o SQL gerado no console)     |

---

Projeto com fins educacionais.
