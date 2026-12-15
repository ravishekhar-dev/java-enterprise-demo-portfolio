# Troubleshooting Log

## 2026-12 Kafka Producer Metadata Error

Issue:

Topic not available in metadata.

Resolution:

Exposed Kafka port 9092 from Docker container.

---

## 2026-12 Kafka Consumer Startup Failure

Issue:

No bean named kafkaListenerContainerFactory.

Resolution:

Correct bootstrap server configuration and dependencies.