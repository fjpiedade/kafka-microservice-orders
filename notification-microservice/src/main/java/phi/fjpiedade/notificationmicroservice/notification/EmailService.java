package phi.fjpiedade.notificationmicroservice.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import phi.fjpiedade.basemicroservice.dto.OrderEvent;

@Service
public class EmailService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(EmailService.class);

    public void sendOrderStatusEmail(OrderEvent event) {

        String subject = switch (event.getStatus()) {
            case ORDER_PROCESSED -> "✅ Encomenda processada";
            case ORDER_REJECTED  -> "❌ Encomenda rejeitada";
            case ORDER_COMPLETED -> "🎉 Encomenda concluída";
            default -> "📦 Atualização da encomenda";
        };

        String body = String.format("""
            Olá,

            A sua encomenda %s foi atualizada.

            Status: %s
            Produto: %s
            Quantidade: %d

            Obrigado pela preferência!
            """,
                event.getOrderId(),
                event.getStatus(),
                event.getPayload().getProductId(),
                event.getPayload().getQuantity()
        );

        // 🔥 SIMULA ENVIO
        LOGGER.info(
                """
                ========== EMAIL ==========
                To: {}
                Subject: {}
                Body:
                {}
                ===========================
                """,
                event.getPayload().getEmail(),
                subject,
                body
        );
    }
}
