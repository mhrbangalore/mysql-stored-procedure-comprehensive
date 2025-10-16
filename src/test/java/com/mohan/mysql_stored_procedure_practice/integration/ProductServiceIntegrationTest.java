//package com.mohan.mysql_stored_procedure_practice.integration;
//
//import com.mohan.mysql_stored_procedure_practice.AbstractIntegrationTest;
//import com.mohan.mysql_stored_procedure_practice.exception.ProductStockException;
//import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
//import com.mohan.mysql_stored_procedure_practice.repository.ProductRepository;
//import com.mohan.mysql_stored_procedure_practice.service.ProductService;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.dao.DataAccessException;
//import org.springframework.test.context.ActiveProfiles;
//
//import java.math.BigDecimal;
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertThrows;
//
//
//public class ProductServiceIntegrationTest extends AbstractIntegrationTest {
//
//    @Autowired
//    private ProductService productService;
//
//    @Autowired
//    private ProductRepository productRepository;
//
//    @Test
//    void testThatProductsAboveMinPriceReturnsCorrectList(){
//        List<ProductDTO> productDTOS = productService.getProductsAboveMinPrice(new BigDecimal("100"));
//        assertThat(productDTOS.size()).isEqualTo(2);
//    }
//
//    @Test
//    @DisplayName("Test Count of products above min price")
//    void testThatCountOfProductsReturnsCorrectCount(){
//        Integer count = productService.getCountOfProductsAboveMinPrice(new BigDecimal("30.00"));
//        assertEquals(count, Integer.valueOf(3));
//    }
//
//    @Test
//    void testThatReduceProductStockSuccess(){
//        Long productId = productRepository.findProductByName("Laptop").get().getId();
//        productService.reduceProductStock(productId, 5);
//        Integer stockAfterReduction = productRepository.findProductByName("Laptop").get().getStock();
//        assertThat(stockAfterReduction).isEqualTo(5);
//    }
//
//    @Test
//    void testThatReduceProductStockThrowsException(){
//        Long productId = productRepository.findProductByName("Laptop").get().getId();
//        Exception e1 = assertThrows(ProductStockException.class,
//                () -> productService.reduceProductStock(productId, 0));
//        assertThat(e1.getMessage()).contains("Quantity must be greater than zero");
//
//        Exception e2 = assertThrows(ProductStockException.class,
//                () -> productService.reduceProductStock(productId, 10000));
//        assertThat(e2.getMessage()).contains("Insufficient stock");
//    }
//}
