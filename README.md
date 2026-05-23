# Sistema de Controle de Estoque

Projeto desenvolvido em Java Swing com padrão MVC, JDBC e PostgreSQL.

## Como executar

1. Crie o banco de dados `papelaria` no PostgreSQL.
2. Execute o script [sql/papelaria_postgres.sql](sql/papelaria_postgres.sql).
3. Abra o projeto no Eclipse.
4. Confirme o driver [lib/postgresql-42.7.4.jar](lib/postgresql-42.7.4.jar) no classpath.
5. Execute a classe [src/visao/MenuPrincipalView.java](src/visao/MenuPrincipalView.java).

## Credenciais do banco

- usuário: `postgres`
- senha: `admin123`

## Observação

O sistema inicia pela tela principal, onde é possível acessar o cadastro e a consulta de produtos.