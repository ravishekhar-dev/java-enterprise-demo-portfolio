# Kafka Learning Notes

## Environment

### Local Setup

- Docker Desktop
- Apache Kafka Docker Image
- Spring Boot Producer
- Spring Boot Consumer

---

## Topic

```text
t-hello
```

---

## Producer

Uses:

```java
KafkaTemplate<String,String>
```

Example:

```java
kafkaTemplate.send("t-hello","Hello");
```

---

## Consumer

Uses:

```java
@KafkaListener(topics = "t-hello")
```

Example:

```java
@KafkaListener(topics = "t-hello")
public void consume(String message) {
    System.out.println(message);
}
```

---

## Issues Encountered

### Topic Metadata Timeout

Error:

```text
Topic t-hello not present in metadata after 60000 ms
```

Cause:

Kafka port not exposed from Docker container.

Solution:

```bash
docker run -p 9092:9092
```

---

### Missing kafkaListenerContainerFactory

Error:

```text
No bean named kafkaListenerContainerFactory available
```

Cause:

Consumer configuration issue.

Solution:

Verify:

```yaml
spring:
  kafka:
    bootstrap-servers: localhost:9092
```

and include:

```gradle
implementation 'org.springframework.kafka:spring-kafka'
```

---

## Future Topics

- Consumer Groups
- JSON Serialization
- Dead Letter Topics
- Retries
- Transactions
- Exactly Once Processing