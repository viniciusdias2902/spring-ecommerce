package tech.viniciusdias.ecommerce.controller.dto;

public record PaginationDto(int page, int pageSize, Long totalElements, int totalPages) {
}
