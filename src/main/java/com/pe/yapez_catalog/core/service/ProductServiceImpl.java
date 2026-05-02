package com.pe.yapez_catalog.core.service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.pe.yapez_catalog.core.mapper.ProductMapper;
import com.pe.yapez_catalog.core.repository.ProductRepository;
import com.pe.yapez_catalog.core.dto.ProductDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductDto> getAllProducts() {
        return productMapper.toProductDtoList(productRepository.findAll());
    }

    @Override
    public ProductDto getProductById(Integer id) {
        return productRepository.findById(id)
                .map(productMapper::toProductDto)
                .orElse(null);
    }

    @Override
    public List<ProductDto> getRandomProducts() {

        List<Integer> intElements = this.obtenerCuatroNumerosAleatorios(1000, 10000);

        return productMapper.toProductDtoList(productRepository.findAllById(intElements));
    }

    public List<Integer> obtenerCuatroNumerosAleatorios(int limiteInferior, int limiteSuperior) {

        if (limiteInferior > limiteSuperior) {
            throw new IllegalArgumentException("El límite inferior no puede ser mayor al superior");
        }

        Random random = new Random();
        int[] numeros = new int[4];

        for (int i = 0; i < numeros.length; i++) {
            // nextInt((max - min) + 1) + min -> genera entre min y max inclusive
            numeros[i] = random.nextInt(limiteSuperior - limiteInferior + 1) + limiteInferior;
        }

        return Arrays.stream(numeros).boxed().collect(Collectors.toList());
    }

    @Override
    public Page<ProductDto> getPaginatedProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(productMapper::toProductDto);
    }

}
