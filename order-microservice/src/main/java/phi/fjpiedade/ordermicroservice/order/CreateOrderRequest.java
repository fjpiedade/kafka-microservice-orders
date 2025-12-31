package phi.fjpiedade.ordermicroservice.order;

public record CreateOrderRequest(
        String productId,
        long quantity,
        double price,
        String email
) {}
