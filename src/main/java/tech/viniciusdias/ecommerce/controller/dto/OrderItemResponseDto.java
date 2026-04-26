package tech.viniciusdias.ecommerce.controller.dto;

import tech.viniciusdias.ecommerce.entity.OrderItemEntity;

import java.math.BigDecimal;

public record OrderItemResponseDto(BigDecimal salePrice, long quantity, ProductResponseDto product) {
    public static OrderItemResponseDto fromEntity(OrderItemEntity orderItemEntity) {
        return new OrderItemResponseDto(
                orderItemEntity.getValue(),
                orderItemEntity.getQuantity(),
                ProductResponseDto.fromEntity(orderItemEntity.getOrderItemId().getProduct())
        );
    }
}
