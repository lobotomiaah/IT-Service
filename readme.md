# IT-Service — Help Desk Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow?style=for-the-badge)

## About

IT-Service is a help desk management system designed to simulate
an IT support environment, allowing users to register, track
and manage technical support tickets.

The project focuses on object-oriented programming, database
integration, software architecture and IT service management.

## Features

- Interactive command-line interface (CLI).
- Ticket registration.
- Ticket priority classification.
- Ticket status management.
- Object-oriented architecture.
- SQLite database integration (in development).

## Technologies

- Java
- JDBC
- SQLite
- Git
- IntelliJ IDEA

## Project Structure

```text
IT-Service/
├── src/
│   ├── Main.java
│   ├── database/
│   │   └── Database.java
│   ├── model/
│   │   ├── Chamado.java
│   │   ├── Prioridade.java
│   │   └── Status.java
│   └── service/
│       └── ChamadoService.java
├── .gitignore
└── README.md
```

## Ticket Status

| Status | Description |
| --- | --- |
| ABERTO | Open ticket |
| EM_ATENDIMENTO | Ticket in progress |
| RESOLVIDO | Issue resolved |
| FECHADO | Closed ticket |

## Priority Levels

| Priority | Description |
| --- | --- |
| BAIXA | Low priority |
| MEDIA | Medium priority |
| ALTA | High priority |
| CRITICA | Critical priority |

## Roadmap

- [x] Initial project structure.
- [x] Interactive terminal menu.
- [x] Ticket model and enums.
- [ ] Complete ticket registration.
- [ ] SQLite database persistence.
- [ ] DAO implementation.
- [ ] List and search tickets.
- [ ] Update ticket status.
- [ ] User and technician management.
- [ ] Ticket history.
- [ ] Maven integration.
- [ ] Automated tests with JUnit.
- [ ] REST API with Spring Boot.
- [ ] PostgreSQL integration.
- [ ] Web interface.
- [ ] Docker support.
- [ ] CI/CD with GitHub Actions.

## Getting Started

Clone the repository:

```bash
git clone https://github.com/lobotomiaah/IT-Service.git
cd IT-Service
```

Open the project in IntelliJ IDEA, configure the required
SQLite JDBC dependency and run `Main.java`.

## Project Goals

This project was created to improve practical knowledge in:

- Object-oriented programming.
- Relational databases and SQL.
- Software architecture.
- IT support and service management.
- Backend development.
- Software testing and automation.

## Development Status

This project is currently under active development.
New features and improvements will be added progressively.

## Author

**Maxwel Ferreira**

Computer Science student interested in software development,
Linux, networking and IT infrastructure.

[GitHub Profile](https://github.com/lobotomiaah)