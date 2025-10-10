package com.mohan.mysql_stored_procedure_practice.service;

import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    ProductDTO addProduct(ProductDTO productDTO);

    List<ProductDTO> getProductsAboveMinPrice(BigDecimal minPrice);

    Integer getCountOfProductsAboveMinPrice(BigDecimal minPrice);

    Integer updatePriceOfProductsByPercentage(Integer percentage);

    Integer createRestockRequest(Integer threshold);

    void reduceProductStock(Long productId, Integer quantity);

}
