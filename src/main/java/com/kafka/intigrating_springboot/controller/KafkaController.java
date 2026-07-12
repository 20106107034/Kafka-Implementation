package com.kafka.intigrating_springboot.controller;


import com.kafka.intigrating_springboot.dto.Order;
import com.kafka.intigrating_springboot.producer.ProducerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final ProducerService producerService;

    public KafkaController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/publish")
    public String publishMessage(@RequestBody Order order) {

        producerService.sendMessage(order);

        return  "message is recived";
    }
}
