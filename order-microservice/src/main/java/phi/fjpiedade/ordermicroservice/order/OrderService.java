package phi.fjpiedade.ordermicroservice.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import phi.fjpiedade.basemicroservice.dto.OrderStatus;

import java.util.UUID;

@Service
public class OrderService {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderService.class);

    public Order createOrder(CreateOrderRequest orderRequest) {
        Order order =  new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setProductId(orderRequest.productId());
        order.setQuantity(orderRequest.quantity());
        order.setPrice(orderRequest.price());
        order.setEmail(orderRequest.email());
        order.setStatus(OrderStatus.ORDER_RECEIVED);

        LOGGER.info("Order created with id: {}", order.getOrderId());
       return order;
    }
}
