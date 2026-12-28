package com.learn.kafka.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;

//@Service
public class FixedRateConsumer {
    private static final Logger LOG = LoggerFactory.getLogger(FixedRateConsumer.class);

    @KafkaListener(topics = "t-fixedrate", groupId = "g1")
    public void consumeFixedRateMessage(String msg) throws Exception {
        LOG.info("Received: Consuming Messages " + msg);
        // System.out.println("Received: " + msg);
    }

}
