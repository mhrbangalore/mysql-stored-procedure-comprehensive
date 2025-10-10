package com.mohan.mysql_stored_procedure_practice.utils;

import com.mohan.mysql_stored_procedure_practice.model.Product;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;

import java.math.BigDecimal;

public class TestDataUtil {

    public static Product createTestProduct1(){
        return Product.builder()
                .id(1L)
                .name("Product 1")
                .price(new BigDecimal("2.99"))
                .stock(2)
                .build();
    }

    public static Product createTestProduct2(){
        return Product.builder()
                .id(2L)
                .name("Product 2")
                .price(new BigDecimal("12.99"))
                .stock(22)
                .build();
    }

    public static Product createTestProduct3(){
        return Product.builder()
                .id(3L)
                .name("Product 1")
                .price(new BigDecimal("22.99"))
                .stock(222)
                .build();
    }

    public static ProductDTO createTestProductDTO1(){
        return ProductDTO.builder()
                .name("Product 1")
                .price(new BigDecimal("2.99"))
                .stock(2)
                .build();
    }

    public static ProductDTO createTestProductDTO2(){
        return ProductDTO.builder()
                .name("Product 2")
                .price(new BigDecimal("12.99"))
                .stock(22)
                .build();
    }

    public static ProductDTO createTestProductDTO3(){
        return ProductDTO.builder()
                .name("Product 2")
                .price(new BigDecimal("22.99"))
                .stock(222)
                .build();
    }
}
