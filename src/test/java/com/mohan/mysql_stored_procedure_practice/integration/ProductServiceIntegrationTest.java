package com.mohan.mysql_stored_procedure_practice.integration;

import com.mohan.mysql_stored_procedure_practice.AbstractIntegrationTest;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import com.mohan.mysql_stored_procedure_practice.service.ProductService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;

@SpringBootTest
public class ProductServiceIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private ProductService productService;

    @Test
    void testThatProductsAboveMinPriceReturnsCorrectList(){
        List<ProductDTO> productDTOS = productService.getProductsAboveMinPrice(new BigDecimal("100"));
        assertThat(productDTOS.size()).isEqualTo(2);
    }

    @Test
    @DisplayName("Test Count of products above min price")
    void testThatCountOfProductsReturnsCorrectCount(){
        Integer count = productService.getCountOfProductsAboveMinPrice(new BigDecimal("30.00"));
        assertEquals(count, Integer.valueOf(3));
    }
}
