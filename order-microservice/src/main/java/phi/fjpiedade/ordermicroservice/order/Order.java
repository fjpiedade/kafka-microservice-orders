package phi.fjpiedade.ordermicroservice.order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import phi.fjpiedade.basemicroservice.dto.OrderStatus;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private String orderId;

    private String productId;
    private long quantity;
    private double price;
    private String email;

    private OrderStatus status;
}
