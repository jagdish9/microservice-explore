package com.intensedeep.legislateservice.controller;

import com.intensedeep.legislateservice.model.Order;
import com.intensedeep.legislateservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/placeOrder")
    public String createOrder(@RequestBody Order order) {
        orderService.createOrder(order);
        log.info("Order triggered from controller");
        return "Order placed successfully!";
    }
}
