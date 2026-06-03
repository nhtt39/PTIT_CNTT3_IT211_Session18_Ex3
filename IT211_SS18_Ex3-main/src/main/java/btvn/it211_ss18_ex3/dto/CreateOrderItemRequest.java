package btvn.it211_ss18_ex3.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderItemRequest {

    private Long productId;

    private Integer quantity;
}