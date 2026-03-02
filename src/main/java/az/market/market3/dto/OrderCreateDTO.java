package az.market.market3.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCreateDTO {
    private Long userId;
    private Long productId;
    private Integer quantity;

}
