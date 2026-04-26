package tech.viniciusdias.ecommerce.service;

import org.springframework.stereotype.Service;
import tech.viniciusdias.ecommerce.controller.dto.CreateOrderDto;
import tech.viniciusdias.ecommerce.controller.dto.CreateOrderItemDto;
import tech.viniciusdias.ecommerce.entity.*;
import tech.viniciusdias.ecommerce.execption.CreateOrderException;
import tech.viniciusdias.ecommerce.repository.OrderRepository;
import tech.viniciusdias.ecommerce.repository.ProductRepository;
import tech.viniciusdias.ecommerce.repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public OrderEntity createOrder(CreateOrderDto dto) {
        OrderEntity order = new OrderEntity();
        UserEntity user = validateUser(dto.userId());
        var orderItems = validateOrderItems(order, dto.items());
        var total = calculateOrderTotal(orderItems);
        order.setUser(user);
        order.setItems(orderItems);
        order.setTotalValue(total);
        return orderRepository.save(order);
    }

    private UserEntity validateUser(UUID userId) {
        return userRepository.findById(userId).orElseThrow(() -> new CreateOrderException("User not found"));
    }

    private List<OrderItemEntity> validateOrderItems(OrderEntity order, List<CreateOrderItemDto> items) {
        if (items.isEmpty()) {
            throw new CreateOrderException("order item is empty");
        }
        return items.stream().map(orderItemDto -> getOrderItem(order, orderItemDto)).toList();
    }

    private OrderItemEntity getOrderItem(OrderEntity order, CreateOrderItemDto dto) {
        OrderItemEntity orderItem = new OrderItemEntity();
        var id = new OrderItemId();
        ProductEntity product = getProduct(dto.productId());
        id.setOrder(order);
        id.setProduct(product);
        orderItem.setOrderItemId(id);
        orderItem.setQuantity(dto.quantity());
        orderItem.setValue(product.getPrice());
        return orderItem;
    }

    private ProductEntity getProduct(Long productId) {
        return productRepository.findById(productId).orElseThrow(() -> new CreateOrderException("Product not found"));
    }

    private BigDecimal calculateOrderTotal(List<OrderItemEntity> items) {
        return items.stream().map(i -> i.getValue().multiply(BigDecimal.valueOf(i.getQuantity()))).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
    }

}
