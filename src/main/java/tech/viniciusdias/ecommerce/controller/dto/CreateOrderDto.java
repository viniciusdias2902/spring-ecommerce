package tech.viniciusdias.ecommerce.controller.dto;


import java.util.List;
import java.util.UUID;

public record CreateOrderDto(UUID userId, List<CreateOrderItemDto> items) {
}
