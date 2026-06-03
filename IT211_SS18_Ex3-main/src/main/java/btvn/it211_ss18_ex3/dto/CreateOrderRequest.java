package btvn.it211_ss18_ex3.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateOrderRequest {

    private List<CreateOrderItemRequest> items;
}