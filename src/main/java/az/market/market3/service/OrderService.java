package az.market.market3.service;

import az.market.market3.entity.Order;
import az.market.market3.entity.Product;
import az.market.market3.entity.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import az.market.market3.repository.OrderRepository;
import az.market.market3.repository.ProductRepository;
import az.market.market3.repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;


    public Order createOrderWithEntity(Long userId, Long productId, Integer quantity) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("İstifadəçi tapılmadı"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Məhsul tapılmadı"));

        if (product.getStock() < quantity) {
            throw new RuntimeException("Kifayət qədər məhsul yoxdur");
        }

        BigDecimal totalPrice = product.getPrice().multiply(BigDecimal.valueOf(quantity));

        if (user.getBalance().compareTo(totalPrice) < 0) {
            throw new RuntimeException("Kifayət qədər vəsait yoxdur");
        }

        user.setBalance(user.getBalance().subtract(totalPrice));
        product.setStock(product.getStock() - quantity);

        Order order = Order.builder()
                .user(user)
                .product(product)
                .quantity(quantity)
                .totalPrice(totalPrice)
                .build();

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order tapılmadı"));
    }
}

