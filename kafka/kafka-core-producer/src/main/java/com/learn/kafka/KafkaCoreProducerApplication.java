package com.learn.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.learn.kafka.producer.KafkaKeyProducer;


@SpringBootApplication
// @EnableScheduling
public class KafkaCoreProducerApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(KafkaCoreProducerApplication.class, args);
	}

	// @Autowired
	// private HelloKafkaProducer producer;

	@Autowired
	private KafkaKeyProducer kafkaKeyProducer;

	@Override
	public void run(String... args) throws Exception {
		// producer.sendHelloMessage(
		// 	"Ravi " + ThreadLocalRandom.current().nextInt(1000));
	
		// FOR KAFKA KEY PRODUCER send 30 unique messages with keys key1, key2, key3
		for (int i = 0; i < 30; i++) {
			String key = "key -> " + (i % 3 + 1); // key1, key2, key3
			String message = "Message -> " + i;
			kafkaKeyProducer.sendMessage(key, message);
		}
		// for (int i = 0; i < 1000; i++) {
		// 	String key = "key -> " + (i % 3 + 1); // key1, key2, key3
		// 	String message = "Message -> " + i;

		// 	kafkaKeyProducer.sendMessage(key, message);
		// 	TimeUnit.SECONDS.sleep(2); // Sleep for 2 seconds between messages
		// }	

	}
}