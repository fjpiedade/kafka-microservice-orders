package phi.fjpiedade.basemicroservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {
    private UUID eventId;
    private Instant occurredAt;

    private String orderId;
    private OrderStatus status;

    private OrderPayload payload;
}
