package phi.fjpiedade.stockmicroservice.stock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
import phi.fjpiedade.basemicroservice.dto.OrderEvent;
import phi.fjpiedade.basemicroservice.dto.OrderStatus;

@Service
public class StockConsumer {

    private final StockService stockService;
    private final StockProducer stockProducer;

    private static final Logger LOGGER = LoggerFactory.getLogger(StockConsumer.class);

    public StockConsumer(StockService stockService, StockProducer stockProducer) {
        this.stockService = stockService;
        this.stockProducer = stockProducer;
    }

    @KafkaListener(
            topics = "order-notification",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumerOder(OrderEvent orderEvent, Acknowledgment ack) {
        LOGGER.info("Event received: orderId={}, status={}",
                orderEvent.getOrderId(),
                orderEvent.getStatus());
        if (orderEvent.getStatus() != OrderStatus.ORDER_RECEIVED) {
            ack.acknowledge();
            LOGGER.info("Consumer received the order id: {} event with status: {}", orderEvent.getOrderId(), orderEvent.getStatus());
            return;
        }

        boolean available = stockService.hasStock(
                orderEvent.getPayload().getProductId(),
                orderEvent.getPayload().getQuantity()
        );

        OrderStatus newStatus = available ? OrderStatus.ORDER_PROCESSED : OrderStatus.ORDER_REJECTED;

        stockProducer.publishStatusChange(orderEvent, newStatus);
        LOGGER.info("Consumed and Publish the order id: {} received with status: {}", orderEvent.getOrderId(), newStatus);

        ack.acknowledge();
    }
}
