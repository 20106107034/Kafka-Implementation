package com.kafka.intigrating_springboot.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    @KafkaListener(
            topics = "order-topic",
            groupId = "my-group"
    )
    public void consumeMessage(String message) {

        System.out.println("--------------------------------");
        System.out.println("Received Message : " + message);
        System.out.println("--------------------------------");

    }
}
