package com.pe.yapez_catalog.core.service;

import java.util.List;

import com.pe.yapez_catalog.core.dto.ProductDto;

public interface ProductService {

    List<ProductDto> getAllProducts();

    ProductDto getProductById(Integer id);

    List<ProductDto> getRandomProducts();

}
