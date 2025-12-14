package com.example.kafkaproducer;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class MessageController {

    // KafkaTemplate is the standard Spring way to send messages
    private final KafkaTemplate<String, String> kafkaTemplate;

    @PostMapping
    public void publishMessage(@RequestBody String message) {
        // Send the message to our "message_topic"
        kafkaTemplate.send("message_topic", message);
    }
}