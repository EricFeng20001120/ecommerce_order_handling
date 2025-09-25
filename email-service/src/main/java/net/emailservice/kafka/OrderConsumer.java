package net.emailservice.kafka;

import net.basedomain.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderConsumer.class);

    @KafkaListener(topics = "${kafka.topic.order-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(OrderEvent orderEvent) {
        LOGGER.info("Order event received in Email Service => {}", orderEvent.toString());

        // Process email notification logic here
        processEmailNotification(orderEvent);
    }

    private void processEmailNotification(OrderEvent orderEvent) {
        LOGGER.info("Processing email notification for order: {}", orderEvent.getOrder().getOrderId());
        
        // Simulate email sending
        String customerEmail = "customer" + orderEvent.getOrder().getCustomerId() + "@example.com";
        LOGGER.info("Sending order confirmation email to: {}", customerEmail);
        LOGGER.info("Email content: Order {} has been placed successfully. Total amount: ${}", 
                   orderEvent.getOrder().getOrderId(), orderEvent.getOrder().getTotalAmount());
        
        LOGGER.info("Email notification sent for order: {}", orderEvent.getOrder().getOrderId());
    }
}
