package com.learn.kafka.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;

// @Service
public class FixedRate2Producer {
    private static final Logger LOG = LoggerFactory.getLogger(FixedRateProducer.class);

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private int i = 0;

    @Scheduled(fixedRate = 2000)
    public void sendFixedRateMessage() throws Exception {
        String msg = "Fixed Rate 2 Message " + i++;
        LOG.info("Sending: " + msg);
        // System.out.println("Sending: " + msg);

        kafkaTemplate.send("t-fixedrate-2", msg)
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
