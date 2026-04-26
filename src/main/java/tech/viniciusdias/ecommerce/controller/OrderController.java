package tech.viniciusdias.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.viniciusdias.ecommerce.controller.dto.*;
import tech.viniciusdias.ecommerce.entity.OrderEntity;
import tech.viniciusdias.ecommerce.service.OrderService;

import java.net.URI;

@RestController
@RequestMapping(path = "/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Void> createOrder(@RequestBody  CreateOrderDto dto) {
        OrderEntity orderEntity = orderService.createOrder(dto);
        return ResponseEntity.created(URI.create("/orders/"+orderEntity.getId())).build();
    }
}
