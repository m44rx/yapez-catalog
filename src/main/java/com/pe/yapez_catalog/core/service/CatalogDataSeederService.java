package com.pe.yapez_catalog.core.service;

import java.util.Locale;
import java.math.BigDecimal;
import java.util.UUID;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.pe.yapez_catalog.core.repository.CategoryRepository;
import com.pe.yapez_catalog.core.repository.InventoryRepository;
import com.pe.yapez_catalog.core.repository.PriceRepository;
import com.pe.yapez_catalog.core.repository.ProductRepository;
import com.pe.yapez_catalog.domain.entity.Category;
import com.pe.yapez_catalog.domain.entity.Dimensions;
import com.pe.yapez_catalog.domain.entity.Inventory;
import com.pe.yapez_catalog.domain.entity.Price;
import com.pe.yapez_catalog.domain.entity.Product;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datafaker.Faker;

@Slf4j
@Component
@RequiredArgsConstructor
public class CatalogDataSeederService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final PriceRepository priceRepository;
    private final InventoryRepository inventoryRepository;

    private final Faker faker = new Faker(Locale.forLanguageTag("es"));

    public void seedData() {
        log.info("Starting data seeding process...");
        // Implementation for seeding catalog data

        // Creamos y guardamos una categoría primero, ya que Product requiere una válida
        Category category = new Category();
        category.setName(faker.commerce().department());
        category.setDescription(faker.lorem().sentence());
        category.setSlug(faker.internet().slug() + "-" + UUID.randomUUID().toString().substring(0, 8));
        category.setIsActive(true);
        category = categoryRepository.save(category);

        Product product = new Product();
        product.setSku("SKU-" + faker.number().digits(8) + "-" + UUID.randomUUID().toString().substring(0, 4));
        product.setBrand(faker.commerce().brand());
        product.setName(faker.commerce().productName());
        product.setDescription(faker.lorem().paragraph());
        product.setCategory(category);
        product.setWeightGrams(BigDecimal.valueOf(faker.number().randomDouble(2, 50, 5000)));
        
        Dimensions dimensions = new Dimensions(
                BigDecimal.valueOf(faker.number().randomDouble(2, 1, 100)),
                BigDecimal.valueOf(faker.number().randomDouble(2, 1, 100)),
                BigDecimal.valueOf(faker.number().randomDouble(2, 1, 100))
        );
        product.setDimensions(dimensions);
        product.setIsActive(faker.bool().bool());

        Product productSaveProduct = productRepository.save(product);

        Price price = new Price();
        price.setProduct(productSaveProduct);
        price.setBasePrice(BigDecimal.valueOf(faker.number().randomDouble(2, 10, 500)));
        price.setDiscountPercentage(BigDecimal.valueOf(faker.number().randomDouble(2, 0, 30)));
        price.setCurrency(faker.options().option("USD", "PEN"));
        price.setValidFrom(LocalDateTime.now());
        price.setValidTo(LocalDateTime.now().plusMonths(faker.number().numberBetween(1, 12)));
        price.setIsCurrent(true);
        priceRepository.save(price);

        Inventory inventory = new Inventory();
        inventory.setProduct(productSaveProduct);
        inventory.setStockQuantity(faker.number().numberBetween(50, 500));
        inventory.setReservedQuantity(faker.number().numberBetween(0, 20));
        inventory.setMinStockThreshold(faker.number().numberBetween(5, 15));
        inventory.setMaxStockThreshold(faker.number().numberBetween(100, 1000));
        inventory.setWarehouseLocation(faker.address().city());
        inventory.setLastRestockedAt(LocalDateTime.now());
        inventoryRepository.save(inventory);

        log.info("Data seeding completed.");

    }

}
