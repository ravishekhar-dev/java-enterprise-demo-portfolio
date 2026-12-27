package com.learn.kafka.consumer;

import java.util.concurrent.TimeUnit;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaKeyConsumer {

    private static final Logger LOG = LoggerFactory.getLogger(KafkaKeyConsumer.class);

    @KafkaListener(topics = "t-multi-partitions",concurrency = "4")
    public void consumeMessage(ConsumerRecord<String, String> record) throws Exception {
        LOG.info("Received message: Key : {}, Partition: {}, Message: {}", record.key(), record.partition(), record.value());
        TimeUnit.MILLISECONDS.sleep(100); // Simulate processing time
    }
}
