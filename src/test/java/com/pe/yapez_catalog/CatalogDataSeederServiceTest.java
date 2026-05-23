package com.pe.yapez_catalog;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
        verify(categoryRepository, times(1)).save(any(Category.class));
        verify(productRepository, times(1)).save(any(Product.class));
        verify(priceRepository, times(1)).save(any(Price.class));
        verify(inventoryRepository, times(1)).save(any(Inventory.class));
    }
}