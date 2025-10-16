//package com.mohan.mysql_stored_procedure_practice.integration;
//
//import com.mohan.mysql_stored_procedure_practice.AbstractIntegrationTest;
//import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
//import com.mohan.mysql_stored_procedure_practice.repository.ProductRepository;
//import org.hamcrest.Matchers;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.MethodSource;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import java.math.BigDecimal;
//import java.util.List;
//import java.util.stream.Stream;
//
//import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
//import static org.hamcrest.Matchers.containsInAnyOrder;
//import static org.hamcrest.Matchers.hasSize;
//import static org.junit.Assert.assertEquals;
//import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@ActiveProfiles("test")
//public class ProductControllerIntegrationTest extends AbstractIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ProductRepository productRepository;
//
//    static Stream<TestCase> minPriceProvider() {
//        return Stream.of(
//                new TestCase(new BigDecimal("100.00"), List.of("Laptop", "Monitor")),
//                new TestCase(new BigDecimal("1000.00"), List.of("Laptop"))
//        );
//    }
//
//    @ParameterizedTest
//    @MethodSource("minPriceProvider")
//    void testGetProductsAboveMinPrice(TestCase testCase) throws Exception {
//        mockMvc.perform(MockMvcRequestBuilders.get("/api/products/min-price")
//                        .param("min_price", String.valueOf(testCase.minPrice()))
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(MockMvcResultMatchers.status().isOk())
//                .andExpect(MockMvcResultMatchers.jsonPath("$.data[*].name", Matchers.containsInAnyOrder(testCase.expectedNames.toArray())))
//                .andExpect(MockMvcResultMatchers.jsonPath("$.data", hasSize(testCase.expectedNames.size())))
//                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Success"));
//    }
//
//    @Test
//    void testUpdateStockSuccess() throws Exception {
//        Long productId = productRepository.findProductByName("Laptop").get().getId();
//        mockMvc.perform(MockMvcRequestBuilders.put("/api/products/update/stock")
//                        .param("productId", String.valueOf(productId))
//                        .param("qty", String.valueOf(5))
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(MockMvcResultMatchers.status().isCreated())
//                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Success"));
//    }
//
//    @Test
//    void testUpdateStockThrowsException() throws Exception {
//        Long productId = productRepository.findProductByName("Laptop").get().getId();
//        mockMvc.perform(MockMvcRequestBuilders.put("/api/products/update/stock")
//                        .param("productId", String.valueOf(productId))
//                        .param("qty", String.valueOf(500000))
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(MockMvcResultMatchers.status().isBadRequest())
//                .andExpect(MockMvcResultMatchers.jsonPath("$.data.detail", Matchers.containsString("Insufficient stock")));
//    }
//
//    private record TestCase(BigDecimal minPrice, List<String> expectedNames) {
//    }
//
//}
