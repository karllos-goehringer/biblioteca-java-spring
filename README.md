# API Biblioteca (Spring Boot)

API REST de empréstimos da biblioteca do campus: categorias, autores, livros, leitores (alunos e professores), empréstimos e multas, com persistência em banco H2.

## Como executar

Requisito: Java 21.

```
./mvnw spring-boot:run
```

No Windows: `mvnw.cmd spring-boot:run`. A API sobe em `http://localhost:8080`.

O banco fica em `./data/biblioteca` (fora do Git). As migrations do Flyway, em `src/main/resources/db/migration`, criam o esquema e os dados iniciais. Para recomeçar do zero, pare a aplicação e apague a pasta `data/`.

## Console do H2

Com a aplicação rodando, acesse `http://localhost:8080/h2-console`:

- JDBC URL: `jdbc:h2:file:./data/biblioteca`
- Usuário: `sa`
- Senha: em branco

## Endpoints

As listagens são paginadas (`page`, `size` até 20 e `sort`, ex.: `?sort=titulo,asc`). Os filtros são opcionais e podem ser combinados.

| Método | URI | Descrição | Sucesso |
|---|---|---|---|
| POST | `/categorias` | cadastra uma categoria | 201 + Location |
| GET | `/categorias` | lista categorias | 200 |
| DELETE | `/categorias/{id}` | remove uma categoria | 204 |
| POST | `/autores` | cadastra um autor | 201 + Location |
| GET | `/autores` | lista autores; filtro `?nome=` | 200 |
| GET | `/autores/{id}` | busca um autor | 200 |
| POST | `/livros` | cadastra um livro (`categoriaId` e `autoresIds`) | 201 + Location |
| GET | `/livros` | lista livros; filtros `?titulo=`, `?autor=`, `?categoriaId=`, `?ano=` e `?disponivel=true\|false` | 200 |
| GET | `/livros/{id}` | busca um livro | 200 |
| GET | `/livros/isbn/{isbn}` | busca um livro pelo ISBN | 200 |
| PUT | `/livros/{id}` | atualiza um livro | 200 |
| DELETE | `/livros/{id}` | remove um livro | 204 |
| POST | `/leitores` | cadastra um leitor | 201 + Location |
| GET | `/leitores` | lista leitores; filtros `?nome=` e `?tipo=ALUNO\|PROFESSOR` | 200 |
| GET | `/leitores/{id}` | busca um leitor | 200 |
| PUT | `/leitores/{id}` | atualiza um leitor | 200 |
| DELETE | `/leitores/{id}` | remove um leitor | 204 |
| POST | `/emprestimos` | realiza um empréstimo | 201 + Location |
| GET | `/emprestimos` | lista empréstimos; filtros `?leitorId=`, `?livroId=`, `?data=AAAA-MM-DD` e `?status=ATIVO\|DEVOLVIDO` | 200 |
| GET | `/emprestimos/{id}` | busca um empréstimo | 200 |
| POST | `/emprestimos/{id}/devolucao` | registra a devolução e calcula a multa | 200 |
| GET | `/emprestimos/atrasados` | lista os empréstimos ativos com prazo vencido | 200 |
| GET | `/relatorios/livros-mais-emprestados` | ranking de livros; `?limite=` (padrão 5) | 200 |
| GET | `/multas` | lista multas; filtros `?emprestimoId=` e `?leitorId=` | 200 |
| GET | `/multas/{id}` | busca uma multa | 200 |
| POST | `/multas/{id}/pagamento` | registra o pagamento de uma multa | 200 |

## Decisões de projeto

- **Esquema só pelo Flyway:** `ddl-auto: validate`; o Hibernate apenas confere o mapeamento.
- **DTOs montados no service:** com `open-in-view: false`, as relações LAZY são lidas dentro da transação.
- **Transações:** `readOnly` na classe e `@Transactional` nas gravações, com dirty checking nas atualizações.
- **Concorrência:** `@Version` em `Livro`; na disputa pelo último exemplar, a segunda requisição recebe 409.
- **Filtros com Specifications:** filtro não informado não entra na consulta. O de autor usa `EXISTS`, para não repetir livros com mais de um autor.
- **Sem N+1:** `@EntityGraph` nas relações `@ManyToOne` e carga em lote (`default_batch_fetch_size`) nas coleções.
- **Multa como entidade própria:** em vez de um campo em `Emprestimo`, para registrar o pagamento e separar atraso de avaria (herança SINGLE_TABLE). A resposta do empréstimo traz a lista `multas`.
- **Regras e políticas por Strategy:** cada regra de negócio é uma classe em `service/regra`; prazos, limites e multas por tipo de leitor ficam em `service/strategy`, com valores do `application.yml`.

## Postman

Collection em `postman/biblioteca.postman_collection.json`.
