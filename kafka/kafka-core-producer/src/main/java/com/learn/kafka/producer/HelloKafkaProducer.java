package com.learn.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class HelloKafkaProducer {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendHelloMessage(String name) throws Exception {
        String msg = "Hello, " + name;

        kafkaTemplate.send("t-hello", msg)
            .whenComplete((result, ex) -> {
                if (ex == null) {
                    System.out.println("Sent: " + msg);
                } else {
                    ex.printStackTrace();
                }
            });

        kafkaTemplate.flush();
    
    }

}
