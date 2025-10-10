package com.mohan.mysql_stored_procedure_practice.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDTO {
    private Long id;

    @NotBlank(message = "Product name is mandatory and cannot be blank")
    private String name;

    @NotNull(message = "Price is mandatory")
    @DecimalMin(value = "0.0", message = "Price cannot be negative or zero")
    private BigDecimal price;

    @NotNull(message = "Stock is mandatory")
    @Min(value = 1, message = "Stock should be greater than zero")
    private Integer stock;
}
