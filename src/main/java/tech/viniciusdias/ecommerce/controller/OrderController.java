package tech.viniciusdias.ecommerce.controller;

import org.aspectj.weaver.ast.Or;
import org.hibernate.query.Order;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.viniciusdias.ecommerce.controller.dto.*;
import tech.viniciusdias.ecommerce.entity.OrderEntity;
import tech.viniciusdias.ecommerce.entity.UserEntity;
import tech.viniciusdias.ecommerce.service.OrderService;

import java.net.URI;
import java.util.Optional;
import java.util.UUID;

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

    @GetMapping
    public ResponseEntity<ApiResponse<OrderSummaryDto>> listOrders(@RequestParam(defaultValue = "0") int page,
                                                         @RequestParam(defaultValue = "10") int pageSize) {
        Page<OrderSummaryDto> ordersPage = orderService.findAll(page, pageSize);
        PaginationDto paginationDto = new PaginationDto(ordersPage.getNumber(),
                                                        ordersPage.getSize(),
                                                        ordersPage.getTotalElements(),
                                                        ordersPage.getTotalPages());
        ApiResponse<OrderSummaryDto> apiResponse = new ApiResponse<>(ordersPage.getContent(), paginationDto);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDto> findOrderById(@PathVariable Long orderId) {
        Optional<OrderEntity> order = orderService.findById(orderId);
        return order.isPresent() ?
                ResponseEntity.ok(OrderResponseDto.fromEntity(order.get())) :
                ResponseEntity.notFound().build();
    }
}
