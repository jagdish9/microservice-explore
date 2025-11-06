package com.intensedeep.legislateservice.service;

import com.intensedeep.legislateservice.model.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /*public OrderService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }*/

    public void createOrder(Order order) {
        order.setOrderId(UUID.randomUUID().toString());
        kafkaTemplate.send("order_topic", order);
        log.info("Order sent: {}", order.getItem());
    }
}
