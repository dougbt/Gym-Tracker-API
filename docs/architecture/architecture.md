# Architecture

## Overview

The Gym Tracker API is a Modular Monolith built with Spring Boot,
using Hexagonal Architecture and pragmatic Domain-Driven Design (DDD).

The architecture is designed to keep business rules independent
from frameworks, databases and external infrastructure.

The initial architecture is intentionally simple and will evolve
as new business requirements are implemented.

---

## High-Level Architecture

```text
                         GYM TRACKER API
                    Modular Monolith
                Hexagonal Architecture
                    Pragmatic DDD


┌───────────────────────────────────────────────────────────────┐
│                       INFRASTRUCTURE                          │
│                                                               │
│  ┌─────────────────┐                         ┌─────────────┐  │
│  │   REST API      │                         │    Config   │  │
│  │   Controllers   │                         │   Spring    │  │
│  └────────┬────────┘                         └─────────────┘  │
│           │                                                   │
│           ▼                                                   │
│  ┌─────────────────────────────────────────────────────────┐  │
│  │                     APPLICATION                         │  │
│  │                                                         │  │
│  │  Use Cases                                              │  │
│  │  ┌───────────────────────────────────────────────────┐  │  │
│  │  │ Create User                                       │  │  │
│  │  │ Create Exercise                                   │  │  │
│  │  │ Create Workout                                    │  │  │
│  │  │ Assign Workout                                    │  │  │
│  │  │ Start Workout                                     │  │  │
│  │  │ Finish Workout                                    │  │  │
│  │  │ Get Workout History                               │  │  │
│  │  └───────────────────────────────────────────────────┘  │  │
│  └────────────────────────┬────────────────────────────────┘  │
│                           │                                   │
│                           ▼                                   │
│  ┌─────────────────────────────────────────────────────────┐  │
│  │                       DOMAIN                            │  │
│  │                                                         │  │
│  │  Entities                                               │  │
│  │  Value Objects                                          │  │
│  │  Aggregates                                             │  │
│  │  Domain Rules                                           │  │
│  │                                                         │  │
│  │  User                                                   │  │
│  │  Exercise                                               │  │
│  │  Workout                                                │  │
│  │  WorkoutExecution                                      │  │
│  └────────────────────────┬────────────────────────────────┘  │
│                           │                                   │
│                    Outbound Ports                             │
│                           │                                   │
│             ┌─────────────┴─────────────┐                    │
│             ▼                           ▼                    │
│  ┌─────────────────────┐     ┌─────────────────────┐         │
│  │     JPA Adapter     │     │    JDBC Adapter     │         │
│  │                     │     │                     │         │
│  │ Spring Data JPA     │     │ Spring JdbcClient   │         │
│  └──────────┬──────────┘     └──────────┬──────────┘         │
│             │                           │                    │
│             └─────────────┬─────────────┘                    │
│                           ▼                                   │
│                    ┌─────────────┐                            │
│                    │ PostgreSQL  │                            │
│                    └─────────────┘                            │
│                                                               │
└───────────────────────────────────────────────────────────────┘