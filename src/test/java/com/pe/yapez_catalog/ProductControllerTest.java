package com.pe.yapez_catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.pe.yapez_catalog.aplication.controller.ProductController;
import com.pe.yapez_catalog.core.dto.ProductDto;
import com.pe.yapez_catalog.core.service.ProductService;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

	@Mock
	private ProductService productService;

	@Test
	void getProductById_whenFound_returnsProduct() throws Exception {
		ProductDto product = new ProductDto(7, "SKU-7", "Product 7", null, null, null, null, null, true, null,
				null);
		when(productService.getProductById(7)).thenReturn(product);
		MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new ProductController(productService)).build();

		mockMvc.perform(get("/api/v1/products/7").accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(7))
				.andExpect(jsonPath("$.sku").value("SKU-7"))
				.andExpect(jsonPath("$.name").value("Product 7"));

		verify(productService).getProductById(7);
	}

	@Test
	void getProductById_whenMissing_returnsNotFound() throws Exception {
		when(productService.getProductById(404)).thenReturn(null);
		MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new ProductController(productService)).build();

		mockMvc.perform(get("/api/v1/products/404"))
				.andExpect(status().isNotFound());

		verify(productService).getProductById(404);
	}

	@Test
	void getRandomProducts_returnsProductList() throws Exception {
		ProductDto product = new ProductDto(7, "SKU-7", "Product 7", null, null, null, null, null, true, null,
				null);
		when(productService.getRandomProducts()).thenReturn(List.of(product));
		MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new ProductController(productService)).build();

		mockMvc.perform(get("/api/v1/products/random"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].id").value(7));

		verify(productService).getRandomProducts();
	}

	@Test
	void getAllProducts_returnsPaginatedProducts() {
		ProductDto product = new ProductDto(7, "SKU-7", "Product 7", null, null, null, null, null, true, null,
				null);
		PageImpl<ProductDto> page = new PageImpl<>(List.of(product));
		when(productService.getPaginatedProducts(any())).thenReturn(page);

		ResponseEntity<?> response = new ProductController(productService).getAllProducts(PageRequest.of(0, 5));

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(response.getBody()).isSameAs(page);
		verify(productService).getPaginatedProducts(any());
	}

}
