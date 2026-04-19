package com.pe.yapez_catalog.core.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.pe.yapez_catalog.domain.entity.Dimensions;

public record ProductDto(
        Integer id,
        String sku,
        String name,
        String description,
        CategoryDto category,
        String brand,
        BigDecimal weightGrams,
        Dimensions dimensions,
        Boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {

}
