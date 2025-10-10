package com.mohan.mysql_stored_procedure_practice.service;

import com.mohan.mysql_stored_procedure_practice.mapper.impl.ProductMapper;
import com.mohan.mysql_stored_procedure_practice.model.Product;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import com.mohan.mysql_stored_procedure_practice.repository.ProductRepository;
import com.mohan.mysql_stored_procedure_practice.service.impl.ProductServiceImpl;
import com.mohan.mysql_stored_procedure_practice.utils.TestDataUtil;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @Mock
    private ProductJdbcRepository productJdbcRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;
    private ProductDTO productDTO;

    @Test
    @DisplayName("Test add product(success)")
    void testThatAddProduct_Success(){
        product = TestDataUtil.createTestProduct1();
        productDTO = TestDataUtil.createTestProductDTO1();
        when(productRepository.save(any(Product.class))).thenReturn(product);
        when(productMapper.mapFrom(productDTO)).thenReturn(product);
        when(productMapper.mapTo(product)).thenReturn(productDTO);

        ProductDTO result = productService.addProduct(productDTO);
        verify(productRepository, times(1)).save(product);
        verify(productMapper).mapFrom(productDTO);
        verify(productMapper).mapTo(product);
        assertNotNull(result);
        assertEquals(result.getName(), product.getName());
    }

    @Test
    @DisplayName("Test get products above input price(success)")
    void testThatGetProductsAboveMinPrice(){
        List<ProductDTO> productDTOList = List.of(TestDataUtil.createTestProductDTO1(),
                TestDataUtil.createTestProductDTO2(), TestDataUtil.createTestProductDTO3());

        when(productJdbcRepository.getProductsAbovePrice(any(BigDecimal.class)))
                .thenReturn(productDTOList);

        BigDecimal minPrice = new BigDecimal("1.00");
        List<ProductDTO> result = productService.getProductsAboveMinPrice(minPrice);
        assertNotNull(result);
        assertEquals(result.size(), 3);
        assertEquals(result, productDTOList);
        verify(productJdbcRepository).getProductsAbovePrice(minPrice);
    }

    @Test
    @DisplayName("Test get products above input price returns empty list")
    void testThatGetProductsAboveMinPriceReturnsEmptyList(){

        when(productJdbcRepository.getProductsAbovePrice(any(BigDecimal.class)))
                .thenReturn(Collections.emptyList());

        BigDecimal minPrice = new BigDecimal("1.00");
        List<ProductDTO> result = productService.getProductsAboveMinPrice(minPrice);
        assertNotNull(result);
        assertTrue(result.isEmpty(), "Expected empty list when no products found");
        verify(productJdbcRepository).getProductsAbovePrice(minPrice);
    }

    @Test
    @DisplayName("Test get products above input price should propagate exceptions")
    void testThatGetProductsAboveMinPriceThrowsException(){

        when(productJdbcRepository.getProductsAbovePrice(any(BigDecimal.class)))
                .thenThrow(new DataAccessResourceFailureException("DB is down"));

        assertThrows(DataAccessResourceFailureException.class, () -> {
           productService.getProductsAboveMinPrice(BigDecimal.TEN);
        });

        verify(productJdbcRepository).getProductsAbovePrice(BigDecimal.TEN);
    }

    @Test
    @DisplayName("Counts products above min price(success)")
    void testThatCountProductsAboveMinPrice(){
        when(productJdbcRepository.countProductAbovePrice(any(BigDecimal.class))).thenReturn(5);

        BigDecimal minPrice = new BigDecimal("23.33");
        Integer result = productService.getCountOfProductsAboveMinPrice(minPrice);
        assertEquals(result.intValue(), 5);
        verify(productJdbcRepository).countProductAbovePrice(minPrice);
    }
























}
