# Sistema de Reservas

Sistema de reservas de salas de reunião feito em java com PostgreSQL.

## Requisitos funcionais
- Cadastrar, listar, atualizar e remover clientes.
- Cadastrar, listar, atualziar e remover salas.
- Criar uma reserva informando cliente, sala, início e fim.
- Cancelar uma reserva.
- Listar servas de um cliente.

## Regras de negócio.
- Não pode existir duas reservas ativas para a mesma sala no mesmo horário.
- O horário de fim deve ser depois do horário de início.
- O e-mail do cliente deve ser único.
- Não é possível reservar no passado.

## Tecnologias
- Java 24
- PostgreSQL
- JDBC
- MAVEN