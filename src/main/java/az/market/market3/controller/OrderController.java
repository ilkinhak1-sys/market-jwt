package az.market.market3.controller;

import az.market.market3.dto.DTOMapper;
import az.market.market3.dto.OrderCreateDTO;
import az.market.market3.dto.OrderDTO;
import az.market.market3.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import az.market.market3.service.OrderService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public OrderDTO create(@RequestBody OrderCreateDTO request) {
        Order order = orderService.createOrderWithEntity(request.getUserId(), request.getProductId(), request.getQuantity());
        return DTOMapper.toOrderDTO(order);
    }


    @GetMapping
    public List<OrderDTO> getAll() {
        return orderService.getAllOrders()
                .stream()
                .map(DTOMapper::toOrderDTO)
                .collect(Collectors.toList());
    }


    @GetMapping("/{id}")
    public OrderDTO getById(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return DTOMapper.toOrderDTO(order);
    }
}

