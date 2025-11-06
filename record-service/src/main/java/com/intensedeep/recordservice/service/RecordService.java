package com.intensedeep.recordservice.service;

import com.intensedeep.recordservice.model.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RecordService {

    @KafkaListener(topics = "order_topic", groupId = "record-group", containerFactory = "kafkaListenerContainerFactory")
    public void consumeOrder(Order order) {
        log.info("Received the order: {}, quantity: {}", order.getItem(), order.getQuantity());
    }
}
