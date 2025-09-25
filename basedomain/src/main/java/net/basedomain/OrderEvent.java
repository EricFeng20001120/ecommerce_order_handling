package net.basedomain;

import java.time.LocalDateTime;

public class OrderEvent {
    private String eventId;
    private String eventType;
    private Order order;
    private LocalDateTime timestamp;

    public OrderEvent() {}

    public OrderEvent(String eventId, String eventType, Order order, LocalDateTime timestamp) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.order = order;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
