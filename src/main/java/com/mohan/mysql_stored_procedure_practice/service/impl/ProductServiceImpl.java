package com.mohan.mysql_stored_procedure_practice.service.impl;

import com.mohan.mysql_stored_procedure_practice.aop.LogStoredProcedure;
import com.mohan.mysql_stored_procedure_practice.exception.ProductStockException;
import com.mohan.mysql_stored_procedure_practice.mapper.impl.ProductMapper;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import com.mohan.mysql_stored_procedure_practice.repository.ProductRepository;
import com.mohan.mysql_stored_procedure_practice.service.ProductJdbcRepository;
import com.mohan.mysql_stored_procedure_practice.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final ProductJdbcRepository productJdbcRepository;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper, ProductJdbcRepository productJdbcRepository) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.productJdbcRepository = productJdbcRepository;
    }

    @Override
    @Transactional
    public ProductDTO addProduct(ProductDTO productDTO) {
        log.info("Product saved - Product Name: {} | Product Price: {} | Product Stock: {}",
                productDTO.getName(), productDTO.getPrice(), productDTO.getStock());
        return productMapper.mapTo(productRepository.save(productMapper.mapFrom(productDTO)));
    }

    @Override
    @LogStoredProcedure("get_products_above_price")
    public List<ProductDTO> getProductsAboveMinPrice(BigDecimal minPrice) {
        return productJdbcRepository.getProductsAbovePrice(minPrice);
    }

    @Override
    @LogStoredProcedure("count_products_above_price")
    public Integer getCountOfProductsAboveMinPrice(BigDecimal minPrice) {
        return productJdbcRepository.countProductAbovePrice(minPrice);
    }

    @Override
    @Transactional
    @LogStoredProcedure("increase_price_by_percent")
    public Integer updatePriceOfProductsByPercentage(Integer percentage) {
        return productJdbcRepository.increasePriceByInputPercentage(percentage);
    }

    @Override
    @Transactional
    @LogStoredProcedure("create_restock_orders")
    public Integer createRestockRequest(Integer threshold) {
        log.info("Executing stored procedure create_restock_orders with threshold={}", threshold);
        Integer count = productJdbcRepository.createRestockOrders(threshold);
        log.info("Complete - Executing stored procedure create_restock_orders, Count of restock orders={}", count);
        return count;
    }

    @Override
    @Transactional
    @LogStoredProcedure("reduce_product_stock")
    public void reduceProductStock(Long productId, Integer quantity) {
        log.info("Executing stored procedure reduce_product_stock with productId={}, quantity={}", productId, quantity);
        try {
            productJdbcRepository.reduceProductStock(productId, quantity);
        } catch (DataAccessException ex){
            String message = ex.getMostSpecificCause().toString();
            int errorCode = parseErrorCode(message);
            throw new ProductStockException(message, errorCode);
        }
        log.info("Complete - Executing stored procedure reduce_product_stock");
    }

    // Extract MySQL_ERRNO from message if available
    private int parseErrorCode(String message) {
        // Example message: "Quantity must be greater than zero; errno: 1001"
        if (message != null && message.matches(".*100\\d.*")) {
            return Integer.parseInt(message.replaceAll(".*?(100\\d).*", "$1"));
        }
        return -1;
    }
}
