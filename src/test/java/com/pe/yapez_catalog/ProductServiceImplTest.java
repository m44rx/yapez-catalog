package com.pe.yapez_catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.pe.yapez_catalog.core.dto.ProductDto;
import com.pe.yapez_catalog.core.mapper.ProductMapper;
import com.pe.yapez_catalog.core.repository.ProductRepository;
import com.pe.yapez_catalog.core.service.ProductServiceImpl;
import com.pe.yapez_catalog.domain.entity.Product;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void getAllProducts_shouldReturnProductDtoList() {
        Product product = new Product();
        ProductDto productDto = mock(ProductDto.class);
        when(productRepository.findAll()).thenReturn(List.of(product));
        when(productMapper.toProductDtoList(anyList())).thenReturn(List.of(productDto));

        List<ProductDto> result = productService.getAllProducts();

        assertThat(result).hasSize(1);
        verify(productRepository).findAll();
        verify(productMapper).toProductDtoList(anyList());
    }

    @Test
    void getProductById_whenExists_shouldReturnProductDto() {
        Integer id = 1;
        Product product = new Product();
        ProductDto productDto = mock(ProductDto.class);
        
        when(productRepository.findById(id)).thenReturn(Optional.of(product));
        when(productMapper.toProductDto(product)).thenReturn(productDto);

        ProductDto result = productService.getProductById(id);

        assertThat(result).isNotNull();
        verify(productRepository).findById(id);
    }

    @Test
    void getProductById_whenNotExists_shouldReturnNull() {
        Integer id = 1;
        when(productRepository.findById(id)).thenReturn(Optional.empty());

        ProductDto result = productService.getProductById(id);

        assertThat(result).isNull();
        verify(productRepository).findById(id);
    }

    @Test
    void getRandomProducts_shouldReturnFourProducts() {
        Product product = new Product();
        ProductDto productDto = mock(ProductDto.class);
        
        when(productRepository.findAllById(anyList())).thenReturn(List.of(product));
        when(productMapper.toProductDtoList(anyList())).thenReturn(List.of(productDto));

        List<ProductDto> result = productService.getRandomProducts();

        assertThat(result).isNotEmpty();
        verify(productRepository).findAllById(anyList());
    }

    @Test
    void obtenerCuatroNumerosAleatorios_shouldReturnNumbersWithinRange() {
        List<Integer> result = productService.obtenerCuatroNumerosAleatorios(1000, 2000);
        assertThat(result).hasSize(4);
        result.forEach(num -> assertThat(num).isBetween(1000, 2000));
    }

    @Test
    void obtenerCuatroNumerosAleatorios_whenMinIsGreaterThanMax_shouldThrowException() {
        assertThatThrownBy(() -> productService.obtenerCuatroNumerosAleatorios(5000, 1000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El límite inferior no puede ser mayor al superior");
    }

    @Test
    void getPaginatedProducts_shouldReturnPageOfProductDto() {
        Pageable pageable = PageRequest.of(0, 10);
        Product product = new Product();
        ProductDto productDto = mock(ProductDto.class);
        Page<Product> page = new PageImpl<>(List.of(product));

        when(productRepository.findAll(pageable)).thenReturn(page);
        when(productMapper.toProductDto(product)).thenReturn(productDto);

        Page<ProductDto> result = productService.getPaginatedProducts(pageable);

        assertThat(result).isNotNull();
        assertThat(result.getContent()).hasSize(1);
        verify(productRepository).findAll(pageable);
    }
}