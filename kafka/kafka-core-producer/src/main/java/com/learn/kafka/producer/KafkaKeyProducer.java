package com.learn.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaKeyProducer {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String key, String message) {
        kafkaTemplate.send("t-multi-partitions", key, message)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        System.out.println("Sent: " + message + " with key: " + key);
                    } else {
                        ex.printStackTrace();
                    }
                });

        kafkaTemplate.flush();
    }
}
