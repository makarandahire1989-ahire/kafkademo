package springboot.kafka.kafkademo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import springboot.kafka.kafkademo.model.Book;
import springboot.kafka.kafkademo.service.KafkaProducerService;

@RestController
public class KafkaController {

    private final KafkaProducerService producerService;

    public KafkaController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

//    @GetMapping("/send")
//    public String sendMessage(@RequestParam String message) {
//        producerService.sendMessage(message);
//        return "Message sent successfully!";
//    }

    @GetMapping("/publish")
    public String sendMessage(@RequestBody Book book) {
        producerService.sendMessage(book);
        return "Message sent successfully!";
    }
}
