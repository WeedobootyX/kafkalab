package se.centipod.kafkalab;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaLabApplication implements CommandLineRunner {

	private final ProducerService producerService;

	public KafkaLabApplication(ProducerService producerService) {
		this.producerService = producerService;
	}

	public static void main(String[] args) {
		SpringApplication.run(KafkaLabApplication.class, args);
	}

	@Override
	public void run(String... args) {
		producerService.sendMessage("Hello from Spring Boot!");
		producerService.sendMessage("Kafka is running 🎉");
	}
}
