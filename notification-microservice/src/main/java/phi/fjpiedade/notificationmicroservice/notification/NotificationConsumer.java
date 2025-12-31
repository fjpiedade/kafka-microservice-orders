package phi.fjpiedade.notificationmicroservice.notification;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import phi.fjpiedade.basemicroservice.dto.OrderEvent;
import org.springframework.kafka.support.Acknowledgment;

@Service
public class NotificationConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationConsumer.class);

    private final EmailService emailService;

    public NotificationConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(
            topics = "order-notification",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumerOrderToNotificationStatus(OrderEvent orderEvent, Acknowledgment ack) {
        LOGGER.info(
                "Notification received: orderId={}, status={}",
                orderEvent.getOrderId(),
                orderEvent.getStatus()
        );

        emailService.sendOrderStatusEmail(orderEvent);

        ack.acknowledge();
    }
}
