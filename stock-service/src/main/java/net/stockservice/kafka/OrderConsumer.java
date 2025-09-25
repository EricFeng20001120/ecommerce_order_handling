package net.stockservice.kafka;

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
        LOGGER.info("Order event received in Stock Service => {}", orderEvent.toString());

        // Process stock update logic here
        processStockUpdate(orderEvent);
    }

    private void processStockUpdate(OrderEvent orderEvent) {
        LOGGER.info("Processing stock update for order: {}", orderEvent.getOrder().getOrderId());
        
        // Simulate stock processing
        orderEvent.getOrder().getItems().forEach(item -> {
            LOGGER.info("Updating stock for product: {} - Quantity: {}", 
                       item.getProductName(), item.getQuantity());
        });
        
        LOGGER.info("Stock update completed for order: {}", orderEvent.getOrder().getOrderId());
    }
}
