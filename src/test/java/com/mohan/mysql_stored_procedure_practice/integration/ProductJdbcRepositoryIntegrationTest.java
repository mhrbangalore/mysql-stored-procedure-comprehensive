package com.mohan.mysql_stored_procedure_practice.integration;

import com.mohan.mysql_stored_procedure_practice.AbstractIntegrationTest;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import com.mohan.mysql_stored_procedure_practice.service.ProductJdbcRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
public class ProductJdbcRepositoryIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private ProductJdbcRepository productJdbcRepository;

    @Test
    void getProductsAbovePrice_shouldReturnMatchingProducts() {
        List<ProductDTO> products = productJdbcRepository.getProductsAbovePrice(new BigDecimal("100"));
        assertThat(products).isNotEmpty();
        assertThat(products).allMatch(p -> p.getPrice().compareTo(new BigDecimal("100")) > 0);
        assertThat(products.size()).isEqualTo(2);
    }

    @Test
    void countProductsAbovePrice_shouldReturnCorrectCount(){
        Integer count = productJdbcRepository.countProductAbovePrice(new BigDecimal("200.00"));
        assertEquals(count, Integer.valueOf(2));
    }

}
