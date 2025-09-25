package net.orderservice.controller;

import net.basedomain.Order;
import net.basedomain.OrderEvent;
import net.orderservice.kafka.OrderProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody Order order) {
        // Set order details
        order.setOrderId(UUID.randomUUID().toString());
        order.setStatus("PENDING");
        order.setOrderDate(LocalDateTime.now());

        // Create order event
        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setEventId(UUID.randomUUID().toString());
        orderEvent.setEventType("ORDER_CREATED");
        orderEvent.setOrder(order);
        orderEvent.setTimestamp(LocalDateTime.now());

        // Send message to Kafka
        orderProducer.sendMessage(orderEvent);

        return ResponseEntity.ok("Order placed successfully with ID: " + order.getOrderId());
    }
}
