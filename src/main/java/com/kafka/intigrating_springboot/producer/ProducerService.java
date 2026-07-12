package com.kafka.intigrating_springboot.producer;

import com.kafka.intigrating_springboot.dto.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProducerService {

    private static final String TOPIC = "order-topic";

    private final KafkaTemplate<String, Order> kafkaTemplate;

    public ProducerService(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(Order order) {


        kafkaTemplate.send(TOPIC, order);
        System.out.println("Message Sent--- : " + order);
    }
}
