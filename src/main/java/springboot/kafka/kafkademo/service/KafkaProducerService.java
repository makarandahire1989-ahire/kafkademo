package springboot.kafka.kafkademo.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import springboot.kafka.kafkademo.model.Book;

@Service
public class KafkaProducerService {

    private static final String TOPIC = "my-topic";
    private final KafkaTemplate<String, Book> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Book> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(Book book) {
        kafkaTemplate.send(TOPIC, book);
        System.out.println("Message sent: " + book);
    }
}
