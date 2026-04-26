package tech.viniciusdias.ecommerce.controller.dto;

import tech.viniciusdias.ecommerce.entity.OrderEntity;
import tech.viniciusdias.ecommerce.entity.OrderItemEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrderResponseDto(Long orderId,
                               BigDecimal total,
                               LocalDateTime orderDate,
                               UUID userId,
                               List<OrderItemResponseDto> items) {
    public static OrderResponseDto fromEntity(OrderEntity entity) {
        return  new OrderResponseDto(
                entity.getId(),
                entity.getTotalValue(),
                entity.getOrderDate(),
                entity.getUser().getUuid(),
                getItems(entity.getItems())
        );
    }

    private static List<OrderItemResponseDto> getItems(List<OrderItemEntity> items) {
        return items.stream().map(OrderItemResponseDto::fromEntity).toList();
    }
}
