package com.lab.order_service.controller;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderController(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public String createOrder(@RequestBody String order) {

        System.out.println("Publishing order event to Kafka: " + order);

        kafkaTemplate.send("order-topic", order);

        return "Order Created & Event Published";
    }
}