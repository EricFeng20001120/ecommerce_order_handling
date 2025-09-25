# E-Commerce Microservices with Kafka

This project demonstrates a Spring Boot microservices architecture using Apache Kafka for event-driven communication.

## Architecture

```
+-------------------+
|  Order Service    |  (Port 8081)
+-------------------+
          |
          | OrderEvent
          v
+---------------------------+
|        Kafka Broker       |
|      (Port 9092)          |
+---------------------------+
        /            \
 OrderEvent        OrderEvent
      v                v
+-------------------+  +-------------------+
|  Stock Service    |  |  Email Service   |
|  (Port 8082)      |  |  (Port 8083)     |
+-------------------+  +-------------------+
```

## Services

### 1. Base Domain
- Shared entities: `Order`, `OrderItem`, `OrderEvent`
- Common data models used across all microservices

### 2. Order Service (Port 8081)
- **REST API**: `/api/orders` (POST)
- **Kafka Producer**: Publishes order events to `order-events` topic
- **Features**: Order placement, event publishing

### 3. Stock Service (Port 8082)
- **Kafka Consumer**: Consumes order events from `order-events` topic
- **Features**: Stock management, inventory updates

### 4. Email Service (Port 8083)
- **Kafka Consumer**: Consumes order events from `order-events` topic
- **Features**: Email notifications, order confirmations

## Prerequisites

- Java 17+
- Maven 3.6+
- Docker & Docker Compose (for Kafka)

## Getting Started

### 1. Start Kafka Infrastructure

```bash
docker-compose up -d
```

### 2. Build Base Domain

```bash
cd basedomain
mvn clean install
```

### 3. Start Microservices

**Order Service:**
```bash
cd order-service
mvn spring-boot:run
```

**Stock Service:**
```bash
cd stock-service
mvn spring-boot:run
```

**Email Service:**
```bash
cd email-service
mvn spring-boot:run
```

### 4. Test the System

**Place an Order:**
```bash
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "CUST001",
    "items": [
      {
        "productId": "PROD001",
        "productName": "Laptop",
        "quantity": 1,
        "price": 999.99
      }
    ],
    "totalAmount": 999.99
  }'
```

## Kafka Configuration

### Topics
- **order-events**: Main topic for order events
  - Partitions: 3
  - Replicas: 1

### Consumer Groups
- **stock-service-group**: Stock Service consumer group
- **email-service-group**: Email Service consumer group

## API Endpoints

### Order Service (Port 8081)
- `POST /api/orders` - Place a new order

### Stock Service (Port 8082)
- Kafka consumer only (no REST endpoints)

### Email Service (Port 8083)
- Kafka consumer only (no REST endpoints)

## Event Flow

1. **Order Placement**: Client sends POST request to Order Service
2. **Event Publishing**: Order Service publishes `OrderEvent` to Kafka
3. **Parallel Processing**: Stock and Email services consume the event simultaneously
4. **Stock Update**: Stock Service processes inventory updates
5. **Email Notification**: Email Service sends confirmation email

## Configuration

Each service has its own `application.properties` with:
- Server port configuration
- Kafka bootstrap servers
- Producer/Consumer serialization settings
- Topic configurations

## Monitoring

Check the logs of each service to see the event flow:
- Order Service: Order creation and event publishing
- Stock Service: Stock update processing
- Email Service: Email notification processing
