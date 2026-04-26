package tech.viniciusdias.ecommerce.controller.dto;

import tech.viniciusdias.ecommerce.entity.TagEntity;

public record TagResponse(Long tagId,
                          String name) {
    public static TagResponse fromEntity(TagEntity tagEntity) {
        return new TagResponse(tagEntity.getId(),
                                tagEntity.getName())          ;
    }
}
