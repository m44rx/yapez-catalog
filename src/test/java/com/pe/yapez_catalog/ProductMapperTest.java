package com.pe.yapez_catalog;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import com.pe.yapez_catalog.core.dto.CategoryDto;
import com.pe.yapez_catalog.core.dto.ProductDto;
import com.pe.yapez_catalog.core.mapper.ProductMapper;
import com.pe.yapez_catalog.domain.entity.Category;
import com.pe.yapez_catalog.domain.entity.Dimensions;
import com.pe.yapez_catalog.domain.entity.Product;

class ProductMapperTest {

    private final ProductMapper mapper = Mappers.getMapper(ProductMapper.class);

    @Test
    void mapsProductAndCategoryFieldsInBothDirections() {
        LocalDateTime createdAt = LocalDateTime.of(2026, 1, 2, 3, 4);
        Category category = new Category();
        category.setId(2);
        category.setName("Electronics");
        category.setDescription("Electronic products");
        category.setSlug("electronics");
        category.setIsActive(true);
        category.setCreatedAt(createdAt);
        category.setUpdatedAt(createdAt);

        Product product = new Product();
        product.setId(7);
        product.setSku("SKU-7");
        product.setName("Headphones");
        product.setDescription("Wireless headphones");
        product.setCategory(category);
        product.setBrand("Audio");
        product.setWeightGrams(BigDecimal.valueOf(250));
        product.setDimensions(new Dimensions(BigDecimal.TEN, BigDecimal.valueOf(8), BigDecimal.valueOf(4)));
        product.setIsActive(true);
        product.setCreatedAt(createdAt);
        product.setUpdatedAt(createdAt);

        ProductDto productDto = mapper.toProductDto(product);

        assertThat(productDto.id()).isEqualTo(7);
        assertThat(productDto.sku()).isEqualTo("SKU-7");
        assertThat(productDto.name()).isEqualTo("Headphones");
        assertThat(productDto.description()).isEqualTo("Wireless headphones");
        assertThat(productDto.category()).isEqualTo(
                new CategoryDto(2, "Electronics", "Electronic products", "electronics", true, createdAt, createdAt));
        assertThat(productDto.brand()).isEqualTo("Audio");
        assertThat(productDto.weightGrams()).isEqualByComparingTo("250");
        assertThat(productDto.dimensions()).isEqualTo(product.getDimensions());
        assertThat(productDto.isActive()).isTrue();
        assertThat(productDto.createdAt()).isEqualTo(createdAt);
        assertThat(productDto.updatedAt()).isEqualTo(createdAt);

        Product mappedProduct = mapper.toProduct(productDto);
        assertThat(mappedProduct.getId()).isEqualTo(7);
        assertThat(mappedProduct.getSku()).isEqualTo("SKU-7");
        assertThat(mappedProduct.getName()).isEqualTo("Headphones");
        assertThat(mappedProduct.getDescription()).isEqualTo("Wireless headphones");
        assertThat(mappedProduct.getCategory().getSlug()).isEqualTo("electronics");
        assertThat(mappedProduct.getBrand()).isEqualTo("Audio");
        assertThat(mappedProduct.getWeightGrams()).isEqualByComparingTo("250");
        assertThat(mappedProduct.getDimensions()).isEqualTo(product.getDimensions());
        assertThat(mappedProduct.getIsActive()).isTrue();
        assertThat(mappedProduct.getCreatedAt()).isEqualTo(createdAt);
        assertThat(mappedProduct.getUpdatedAt()).isEqualTo(createdAt);
    }

    @Test
    void mapsNullAndListsWithoutLosingProductOrder() {
        Product first = new Product();
        first.setSku("SKU-1");
        Product second = new Product();
        second.setSku("SKU-2");

        assertThat(mapper.toProductDto(null)).isNull();
        assertThat(mapper.toProduct(null)).isNull();
        assertThat(mapper.toProductDtoList(null)).isNull();
        assertThat(mapper.toProductDtoList(List.of(first, second)))
                .extracting(ProductDto::sku)
                .containsExactly("SKU-1", "SKU-2");
    }
}
