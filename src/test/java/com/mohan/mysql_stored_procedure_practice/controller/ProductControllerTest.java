package com.mohan.mysql_stored_procedure_practice.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mohan.mysql_stored_procedure_practice.mapper.impl.ProductMapper;
import com.mohan.mysql_stored_procedure_practice.model.Product;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import com.mohan.mysql_stored_procedure_practice.service.ProductService;
import com.mohan.mysql_stored_procedure_practice.utils.TestDataUtil;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @MockitoBean
    private ProductService productService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private ProductMapper productMapper = new ProductMapper();

    @Test
    @DisplayName("POST /api/products - Success")
    void testCreateProduct() throws Exception {
        ProductDTO productDTO = TestDataUtil.createTestProductDTO1();
        String request = objectMapper.writeValueAsString(productDTO);
        Product product = TestDataUtil.createTestProduct1();
        when(productService.addProduct(productDTO)).thenReturn(productMapper.mapTo(product));

        mockMvc.perform(MockMvcRequestBuilders.post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Success"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data.name").value(product.getName()))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data.price").value(product.getPrice()));
        verify(productService).addProduct(productDTO);
    }

    @Test
    @DisplayName("POST /api/products - validation error(missing name)")
    void testCreateProduct_ValidationError() throws Exception {
        ProductDTO productDTO = ProductDTO.builder()
                .name("")
                .stock(10)
                .price(new BigDecimal("4.99"))
                .build();

        mockMvc.perform(MockMvcRequestBuilders.post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productDTO)))
                .andExpect(MockMvcResultMatchers.status().isBadRequest())
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Validation Error"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data.status").value(400));

        verify(productService, never()).addProduct(productDTO);
    }

    @Test
    void testThatGetProductsAboveMinPriceReturnsList() throws Exception {
        List<ProductDTO> productDTOS =
                List.of(productMapper.mapTo(TestDataUtil.createTestProduct1()),
                        productMapper.mapTo(TestDataUtil.createTestProduct2()));
        when(productService.getProductsAboveMinPrice(any(BigDecimal.class)))
                .thenReturn(productDTOS);
        mockMvc.perform(MockMvcRequestBuilders.get("/api/products/min-price")
                        .param("min_price", "100.00")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Success"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data", Matchers.hasSize(2)));
        verify(productService).getProductsAboveMinPrice(new BigDecimal("100.00"));
    }

    @Test
    void testThatCountOfProductsAboveMinPrice() throws Exception {
        when(productService.getCountOfProductsAboveMinPrice(any(BigDecimal.class)))
                .thenReturn(3);
        mockMvc.perform(MockMvcRequestBuilders.get("/api/products/min-price/count")
                        .param("min_price", "100.00")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Success"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data").value(3));

        verify(productService).getCountOfProductsAboveMinPrice(new BigDecimal("100.00"));
    }


}
