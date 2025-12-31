package phi.fjpiedade.basemicroservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderPayload {
    private String productId;
    private long quantity;
    private String email;
}
