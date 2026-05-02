package com.pe.yapez_catalog.aplication.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pe.yapez_catalog.core.service.ProductService;
import com.pe.yapez_catalog.core.dto.ProductDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/random")
    public ResponseEntity<List<ProductDto>> getRandomProducts() {
        log.info("Request received to fetch random products");
        return ResponseEntity.ok(productService.getRandomProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable("id") Integer id) {
        log.info("Request received to fetch product with id: {}", id);
        ProductDto product = productService.getProductById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }

    @GetMapping("/all")
    public ResponseEntity<Page<ProductDto>> getAllProducts(Pageable pageable) {
        log.info("Request received to fetch all products");
        return ResponseEntity.ok(productService.getPaginatedProducts(pageable));
    }

}
