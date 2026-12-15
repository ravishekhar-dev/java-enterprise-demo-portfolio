# Java Enterprise Demo Portfolio

A curated portfolio of enterprise-grade Java projects, design patterns, integration examples, cloud services, and development practices.

The purpose of this repository is to showcase hands-on experience with modern enterprise application development and document the learning journey through working examples.

---

## Technology Roadmap

### Java

- Core Java
- Collections
- Streams
- Concurrency
- Design Patterns

### Spring Boot

- REST APIs
- Configuration Management
- Validation
- Exception Handling
- JPA & Hibernate
- Spring Security

### Kafka

- Producers
- Consumers
- Serialization
- Partitioning
- Consumer Groups
- Error Handling

### Cloud

- AWS S3
- AWS SQS
- AWS Lambda
- IAM

### DevOps

- Git
- GitHub
- Docker
- Docker Compose
- Kubernetes
- Jenkins

---

## Current Projects

### Kafka

| Project | Description |
|----------|-------------|
| kafka-core-producer | Spring Boot Kafka producer |
| kafka-core-consumer | Spring Boot Kafka consumer |

---

## Repository Structure

```text
java-enterprise-demo-portfolio
│
├── kafka/
│   ├── kafka-core-producer
│   └── kafka-core-consumer
│
├── springboot/
├── aws/
├── docker/
├── kubernetes/
│
├── docs/
│
├── README.md
├── .gitignore
└── .gitattributes
```

---

## Branching Strategy

```text
main              -> Production
qa                -> Quality Assurance
dev               -> Active Development

feature/*         -> New Features
bugfix/*          -> Fixes
hotfix/*          -> Production Fixes
docs/*            -> Documentation Updates
```

---

## Promotion Flow

```text
feature/*
      ↓
     dev
      ↓
     qa
      ↓
    main
```

---

## Development Standards

- Pull Request based changes
- Feature branch development
- Version controlled documentation
- GitFlow inspired branching strategy
- Enterprise style project organization

---

## Author

Ravi

Enterprise Java | Spring Boot | Kafka | Docker | AWS