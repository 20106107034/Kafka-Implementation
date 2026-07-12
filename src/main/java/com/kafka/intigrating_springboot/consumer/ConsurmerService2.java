package com.kafka.intigrating_springboot.consumer;

import com.kafka.intigrating_springboot.dto.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsurmerService2 {

    @KafkaListener(
            topics = "order-topic",
            groupId = "my-group"
    )
    public void consumeMessage(Order order) {

        System.out.println("--------------------------------");
        System.out.println("Received Message : " + order);
        System.out.println("--------------------------------");

    }
}
