# ADR-001: Arquitetura da aplicação

## Status

Accepted

## Context

O Gym Tracker será desenvolvido como uma aplicação backend Java
com Spring Boot, inicialmente como um Modular Monolith.

O projeto tem como objetivo oferecer uma arquitetura organizada,
testável e preparada para evolução, sem introduzir complexidade
desnecessária para o tamanho atual da aplicação.

## Decision

Adotar:

- Modular Monolith
- Hexagonal Architecture
- DDD pragmático
- PostgreSQL como banco principal
- JPA e JDBC como mecanismos de persistência
- REST como adapter de entrada

O domínio não deve depender diretamente de frameworks ou detalhes
de infraestrutura.

A comunicação com infraestrutura deve ocorrer através de ports.

## Consequences

### Positivas

- Maior separação entre domínio e infraestrutura.
- Facilidade para testar regras de negócio.
- Possibilidade de trocar mecanismos de persistência.
- Preparação para Redis, Kafka e integrações futuras.
- Melhor organização para evolução do projeto.

### Negativas

- Maior quantidade inicial de classes/interfaces.
- Mais abstração do que uma arquitetura CRUD tradicional.
- Necessidade de disciplina para evitar abstrações desnecessárias.

A arquitetura será mantida pragmática e poderá ser simplificada
quando uma abstração não trouxer benefício real.

## Alternatives considered

### Traditional layered architecture

A arquitetura tradicional Controller → Service → Repository
foi considerada, porém não foi escolhida porque o projeto tem
como objetivo também servir como laboratório para práticas
arquiteturais utilizadas em aplicações backend profissionais.

### Microservices

Microservices were not chosen because the current domain and
expected scale do not justify the operational complexity.
The application will initially use a Modular Monolith.