# Changelog

All notable changes to the Java Enterprise Demo Portfolio
are documented here.

Versioning follows Semantic Versioning.

## [Unreleased]

### Planned
- Kafka JSON Producer
- Kafka Consumer Groups
- Kafka Error Handling

## [1.0.0] - Initial Baseline

### Added
- Spring Boot Kafka Producer
- Spring Boot Kafka Consumer
- Apache Kafka running in Docker
- Kafka topic: t-hello
- Gradle project configuration
- Git branching strategy
- Repository documentation

### Fixed
- Kafka topic metadata timeout
- Docker port 9092 connectivity
- Kafka producer asynchronous delivery verification
- Kafka consumer startup configuration

### Technical Stack
- Java
- Spring Boot
- Apache Kafka
- Docker Desktop
- Gradle

## [1.1.0] - MINOR- FEATURE- KAFKA ENHANCEMENTS
- Added FixedRateProducer and FixedRateConsumer
- Added FixedRate2Producer and FixedRate2Consumer
- Added KafkaKeyProducer and KafkaKeyConsumer
- Created Multiple Consumers for Each topic 
- Producing Message with Key
- created  below topics using Command : /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092  --list
    __consumer_offsets
    t-fixedrate  -> new
    t-fixedrate-2 -> new
    t-hello
    t-multi-partitions -> new
