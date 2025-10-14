package com.mohan.mysql_stored_procedure_practice.controller;

import com.mohan.mysql_stored_procedure_practice.model.ApiResponse;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import com.mohan.mysql_stored_procedure_practice.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.responses.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(@RequestBody @Valid ProductDTO productDTO){
        ProductDTO saved = productService.addProduct(productDTO);
        return new ResponseEntity<>(
                new ApiResponse<>("Success", saved, Instant.now(), HttpStatus.CREATED.value()),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/min-price")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getProductsAboveMinPrice(@RequestParam("min_price")BigDecimal minPrice){
        List<ProductDTO> result = productService.getProductsAboveMinPrice(minPrice);
        return new ResponseEntity<>(
                new ApiResponse<>("Success", result, Instant.now(), HttpStatus.OK.value()),
                HttpStatus.OK
        );
    }

    @GetMapping("/min-price/count")
    public ResponseEntity<ApiResponse<Integer>> getCountProductsAboveMinPrice(@RequestParam("min_price")BigDecimal minPrice){
        Integer result = productService.getCountOfProductsAboveMinPrice(minPrice);
        return new ResponseEntity<>(
                new ApiResponse<>("Success", result, Instant.now(), HttpStatus.OK.value()),
                HttpStatus.OK
        );
    }

    @PutMapping("/increase-price")
    public ResponseEntity<ApiResponse<Map<String, Integer>>> increaseAllProductsPriceByInputPercentage(@RequestParam("percent")Integer percent){
        if (percent <= 0){
            throw new IllegalArgumentException("Percentage value should be greater than 0");
        }
        Integer result = productService.updatePriceOfProductsByPercentage(percent);
        Map<String, Integer> map = Map.of("Total updated count", result);
        return new ResponseEntity<>(
                new ApiResponse<>("Success", map, Instant.now(), HttpStatus.OK.value()),
                HttpStatus.OK
        );
    }

    @PostMapping("/restock/{threshold}")
    public ResponseEntity<ApiResponse<Map<String, Integer>>> restock(@PathVariable("threshold")Integer threshold){
        if (threshold <= 0){
            throw new IllegalArgumentException("Threshold value should be greater than 0");
        }
        Integer result = productService.createRestockRequest(threshold);
        Map<String, Integer> map = Map.of("Total restock count", result);
        return new ResponseEntity<>(
                new ApiResponse<>("Success", map, Instant.now(), HttpStatus.CREATED.value()),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/update/stock")
    public ResponseEntity<ApiResponse<String>> reduceStock(@RequestParam("productId") Long productID,
                                                                         @RequestParam("qty") Integer qty){
        productService.reduceProductStock(productID, qty);
        return new ResponseEntity<>(
                new ApiResponse<>("Success", null, Instant.now(), HttpStatus.CREATED.value()),
                HttpStatus.CREATED
        );
    }





















}
