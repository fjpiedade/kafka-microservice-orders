package phi.fjpiedade.ordermicroservice.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import phi.fjpiedade.basemicroservice.dto.OrderEvent;
import phi.fjpiedade.basemicroservice.dto.OrderPayload;
import phi.fjpiedade.basemicroservice.dto.OrderStatus;

import java.time.Instant;
import java.util.UUID;

@Service
public class OrderProducer {
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderProducer.class);

    public OrderProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishOrderReceived(Order order) {

        OrderEvent orderEvent = new OrderEvent(
                UUID.randomUUID(),
                Instant.now(),
                order.getOrderId(),
                OrderStatus.ORDER_RECEIVED,
                new OrderPayload(
                        order.getProductId(),
                        order.getQuantity(),
                        order.getEmail()
                )
        );

        kafkaTemplate.send(
                "order-notification",
                order.getOrderId(),
                orderEvent
        );
        LOGGER.info("Order published on kafka topic-notification with id: {}", orderEvent.getOrderId());
    }
}
