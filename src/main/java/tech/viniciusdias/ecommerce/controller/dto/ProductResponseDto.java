package tech.viniciusdias.ecommerce.controller.dto;

import tech.viniciusdias.ecommerce.entity.ProductEntity;
import tech.viniciusdias.ecommerce.entity.TagEntity;

import java.util.List;

public record ProductResponseDto(Long productId,
                                 String productName,
                                 List<TagResponse> tags) {
    public static ProductResponseDto fromEntity(ProductEntity product) {
        return new ProductResponseDto(product.getId(),
                                      product.getName(),
                                      getTags(product.getTags()));
    }

    private static List<TagResponse> getTags(List<TagEntity> tags) {
       return tags.stream().map(TagResponse::fromEntity).toList();
    }
}
