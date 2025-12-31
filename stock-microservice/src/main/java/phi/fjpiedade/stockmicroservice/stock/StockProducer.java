package phi.fjpiedade.stockmicroservice.stock;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import phi.fjpiedade.basemicroservice.dto.OrderEvent;
import phi.fjpiedade.basemicroservice.dto.OrderStatus;

import java.time.Instant;
import java.util.UUID;

@Service
public class StockProducer {
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public StockProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishStatusChange(OrderEvent orderEventWithPreviousStatus, OrderStatus newStatus) {
        OrderEvent newOrderEvent = new OrderEvent(
                UUID.randomUUID(),
                Instant.now(),
                orderEventWithPreviousStatus.getOrderId(),
                newStatus,
                orderEventWithPreviousStatus.getPayload()
        );

        kafkaTemplate.send("order-notification", orderEventWithPreviousStatus.getOrderId(),newOrderEvent);
    }
}
