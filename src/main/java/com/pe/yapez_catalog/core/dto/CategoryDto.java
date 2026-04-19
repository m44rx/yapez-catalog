package com.pe.yapez_catalog.core.dto;

import java.time.LocalDateTime;

public record CategoryDto(
        Integer id,
        String name,
        String description,
        // Category parentCategory,
        // List<Category> subCategories,
        String slug,
        Boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {

}
