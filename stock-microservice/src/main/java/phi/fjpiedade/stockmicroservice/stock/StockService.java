package phi.fjpiedade.stockmicroservice.stock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class StockService {
    private final Map<String, Long> stock = new ConcurrentHashMap<>();
    private static final Logger LOGGER = LoggerFactory.getLogger(StockService.class);

    public StockService(){
        stock.put("PROD-1", 10L);
        stock.put("PROD-2", 0L);
    }

    public boolean hasStock(String productId, long quantity){
        //return stock.containsKey(productId) && stock.get(productId) == quantity;
        long available = stock.getOrDefault(productId, 0L);
        LOGGER.info("Checking stock: productId={}, requested={}, available={}",
                productId, quantity, available
        );
        return stock.getOrDefault(productId, 0L) >= quantity;
    }
}
