package springboot.kafka.kafkademo.service;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import springboot.kafka.kafkademo.model.Book;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "my-topic", groupId = "group_id")
    public void consume(Book book) {
        System.out.println("Message received: " + book.toString());
    }
}