package com.mohan.mysql_stored_procedure_practice.mapper.impl;

import com.mohan.mysql_stored_procedure_practice.mapper.IMapper;
import com.mohan.mysql_stored_procedure_practice.model.Product;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper implements IMapper<Product, ProductDTO> {
    @Override
    public Product mapFrom(ProductDTO productDTO) {
        return Product.builder().
                id(productDTO.getId())
                .name(productDTO.getName())
                .price(productDTO.getPrice())
                .stock(productDTO.getStock())
                .build();
    }

    @Override
    public ProductDTO mapTo(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .stock(product.getStock())
                .build();
    }
}
