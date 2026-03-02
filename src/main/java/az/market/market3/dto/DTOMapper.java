package az.market.market3.dto;

import az.market.market3.entity.Order;
import az.market.market3.entity.Product;
import az.market.market3.entity.User;

public class DTOMapper {
    public static UserDTO toUserDTO(User user) {
        return UserDTO.builder().id(user.getId()).fullName(user.getFullName()).email(user.getEmail()).balance(user.getBalance()).build();
    }

    public static ProductDTO toProductDTO(Product product) {
        return ProductDTO.builder().id(product.getId()).name(product.getName()).price(product.getPrice()).stock(product.getStock()).build();
    }

    public static OrderDTO toOrderDTO(Order order) {
        return OrderDTO.builder().id(order.getId()).userId(order.getUser().getId()).productId(order.getProduct().getId()).quantity(order.getQuantity()).totalPrice(order.getTotalPrice()).build();
    }
}
