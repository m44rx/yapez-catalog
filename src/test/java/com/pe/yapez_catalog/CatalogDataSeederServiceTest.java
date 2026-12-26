package com.pe.yapez_catalog;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;

import com.pe.yapez_catalog.core.repository.CategoryRepository;
import com.pe.yapez_catalog.core.repository.InventoryRepository;
import com.pe.yapez_catalog.core.repository.PriceRepository;
import com.pe.yapez_catalog.core.repository.ProductRepository;
import com.pe.yapez_catalog.core.service.CatalogDataSeederService;
import com.pe.yapez_catalog.domain.entity.Category;
import com.pe.yapez_catalog.domain.entity.Inventory;
import com.pe.yapez_catalog.domain.entity.Price;
import com.pe.yapez_catalog.domain.entity.Product;

@ExtendWith(MockitoExtension.class)
class CatalogDataSeederServiceTest {

    @Mock
    private ProductRepository productRepository;
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private PriceRepository priceRepository;
    @Mock
    private InventoryRepository inventoryRepository;

    @InjectMocks
    private CatalogDataSeederService catalogDataSeederService;

    @Test
    void seedData_shouldCreateAndSaveFakerEntities() {
        // Arrange: Simulamos que los repositorios devuelven instancias válidas al guardar
        Category savedCategory = new Category();
        Product savedProduct = new Product();
        savedProduct.setCategory(savedCategory);

        when(categoryRepository.save(any(Category.class))).thenReturn(savedCategory);
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);
        when(priceRepository.save(any(Price.class))).thenReturn(new Price());
        when(inventoryRepository.save(any(Inventory.class))).thenReturn(new Inventory());

        // Act: Ejecutamos el seeder
        catalogDataSeederService.seedData();

        // Assert: Verificamos que se haya invocado save() una vez para cada entidad
        ArgumentCaptor<Category> categoryCaptor = ArgumentCaptor.forClass(Category.class);
        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        ArgumentCaptor<Price> priceCaptor = ArgumentCaptor.forClass(Price.class);
        ArgumentCaptor<Inventory> inventoryCaptor = ArgumentCaptor.forClass(Inventory.class);
        verify(categoryRepository, times(1)).save(categoryCaptor.capture());
        verify(productRepository, times(1)).save(productCaptor.capture());
        verify(priceRepository, times(1)).save(priceCaptor.capture());
        verify(inventoryRepository, times(1)).save(inventoryCaptor.capture());

        Category category = categoryCaptor.getValue();
        assertThat(category.getName()).isNotBlank();
        assertThat(category.getSlug()).contains("-");
        assertThat(category.getIsActive()).isTrue();

        Product product = productCaptor.getValue();
        assertThat(product.getSku()).startsWith("SKU-");
        assertThat(product.getCategory()).isSameAs(savedCategory);
        assertThat(product.getWeightGrams()).isGreaterThan(BigDecimal.ZERO);
        assertThat(product.getDimensions()).satisfies(dimensions -> {
            assertThat(dimensions.getLength()).isGreaterThan(BigDecimal.ZERO);
            assertThat(dimensions.getWidth()).isGreaterThan(BigDecimal.ZERO);
            assertThat(dimensions.getHeight()).isGreaterThan(BigDecimal.ZERO);
        });

        Price price = priceCaptor.getValue();
        assertThat(price.getProduct()).isSameAs(savedProduct);
        assertThat(price.getBasePrice()).isGreaterThan(BigDecimal.ZERO);
        assertThat(price.getDiscountPercentage()).isBetween(BigDecimal.ZERO, BigDecimal.valueOf(30));
        assertThat(price.getCurrency()).isIn("USD", "PEN");
        assertThat(price.getValidTo()).isAfter(price.getValidFrom());
        assertThat(price.getIsCurrent()).isTrue();

        Inventory inventory = inventoryCaptor.getValue();
        assertThat(inventory.getProduct()).isSameAs(savedProduct);
        assertThat(inventory.getStockQuantity()).isBetween(50, 499);
        assertThat(inventory.getReservedQuantity()).isBetween(0, 19);
        assertThat(inventory.getMinStockThreshold()).isBetween(5, 14);
        assertThat(inventory.getMaxStockThreshold()).isBetween(100, 999);
        assertThat(inventory.getWarehouseLocation()).isNotBlank();
        assertThat(inventory.getLastRestockedAt()).isNotNull();
    }
}