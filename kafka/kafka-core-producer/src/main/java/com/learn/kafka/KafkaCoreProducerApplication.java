package com.learn.kafka;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.learn.kafka.producer.HelloKafkaProducer;


@SpringBootApplication
public class KafkaCoreProducerApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(KafkaCoreProducerApplication.class, args);
	}

	@Autowired
	private HelloKafkaProducer producer;

	@Override
	public void run(String... args) throws Exception {
		producer.sendHelloMessage(
			"Ravi " + ThreadLocalRandom.current().nextInt(1000));
	}
}