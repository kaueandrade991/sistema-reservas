# Sistema de Reservas

Sistema de reservas via console, em Java com PostgreSQL. Cadastra clientes e recursos (salas, equipamentos, quadras...) e permite reservar um recurso em um intervalo de tempo, **impedindo reservas com horário conflitante**.

Projeto de estudo focado em acesso a banco de dados com JDBC, arquitetura em camadas e regras de negócio.

## Tecnologias

- Java 24
- PostgreSQL 17
- JDBC (driver `org.postgresql`)
- Maven

## Funcionalidades

- Cadastrar e listar clientes
- Cadastrar e listar recursos
- Criar reservas com data e hora de início e fim
- Cancelar reservas (o histórico é mantido, só o status muda)
- Listar reservas

## Regras de negócio

- O fim da reserva deve ser depois do início
- Não é possível reservar no passado
- O cliente e o recurso precisam existir
- Um recurso não pode ter duas reservas ativas no mesmo horário (reservas canceladas não bloqueiam o horário)
- Uma reserva que começa exatamente quando outra termina **não** é considerada conflito

## Arquitetura

```
src/main/java/org/example
├── model      → classes que representam as tabelas (Cliente, Recurso, Reserva, StatusReserva)
├── dao        → acesso ao banco (ConnectionFactory, ClienteDAO, RecursoDAO, ReservaDAO)
├── service    → regras de negócio (ReservaService, RegraDeNegocioException)
└── Main       → menu de console
src/main/resources
└── schema.sql → criação das tabelas
```

## Decisões técnicas

- **Padrão DAO**: o SQL fica isolado nas classes `dao`, e o resto do sistema trabalha com objetos
- **`PreparedStatement`** em todas as consultas com parâmetros, protegendo contra SQL injection
- **Senha do banco fora do código**, lida da variável de ambiente `DB_PASSWORD`
- **`try-with-resources`** para fechar conexões automaticamente
- **Enum `StatusReserva`** em vez de texto solto
- **Exceção própria** (`RegraDeNegocioException`) para separar erro de regra de erro técnico
- **Integridade no banco** também: chaves estrangeiras e `CHECK (fim > inicio)`

## Como rodar

1. Instale o Java 24, o Maven e o PostgreSQL
2. Crie o banco:
   ```sql
   CREATE DATABASE reservas;
   ```
3. Crie as tabelas executando o `src/main/resources/schema.sql` no banco `reservas`
4. Defina a senha do banco na variável de ambiente `DB_PASSWORD`
   (no IntelliJ: *Run → Edit Configurations → Environment variables*)
5. Execute a classe `Main`

> Por padrão a conexão usa `localhost:5432`, banco `reservas` e usuário `postgres` (veja `ConnectionFactory`).

## Próximos passos

- Testes unitários com JUnit
- Transformar em API REST com Spring Boot