package com.example.kafkaconsumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class KafkaListeners {

    @KafkaListener(
            topics = "message_topic",
            groupId = "message-group"
    )
    void listener(String data) {
        log.info("Received message: {} 🎉", data);
    }
}