package com.mohan.mysql_stored_procedure_practice.service;

import com.mohan.mysql_stored_procedure_practice.exception.ProductStockException;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.*;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ProductJdbcRepository {

    private final SimpleJdbcCall getProductsProc;
    private final SimpleJdbcCall countProductsProc;
    private final SimpleJdbcCall updatePriceByPercentProc;
    private final SimpleJdbcCall createRestockOrdersProc;
    private final SimpleJdbcCall reduceProductStockProc;

    public ProductJdbcRepository(JdbcTemplate jdbcTemplate) {
        SimpleJdbcCall getProc = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("get_products_above_price")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlParameter("min_price", Types.DECIMAL)
                )
                .returningResultSet("products", (rs, rowNum) -> {
                    return ProductDTO.builder()
                            .id(rs.getLong("id"))
                            .name(rs.getString("name"))
                            .price(rs.getBigDecimal("price"))
                            .build();
                });
        getProc.compile();
        this.getProductsProc = getProc;

        SimpleJdbcCall countProc = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("count_products_above_price")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlParameter("min_price", Types.DECIMAL),
                        new SqlOutParameter("total_count", Types.INTEGER)
                );
        countProc.compile();
        this.countProductsProc = countProc;

        SimpleJdbcCall updatePriceByPercent = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("increase_price_by_percent")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlInOutParameter("p_percent", Types.INTEGER)
                );
        updatePriceByPercent.compile();
        this.updatePriceByPercentProc = updatePriceByPercent;

        SimpleJdbcCall restock = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("create_restock_orders")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlParameter("p_threshold", Types.INTEGER),
                        new SqlOutParameter("p_inserted", Types.INTEGER)
                );
        restock.compile();
        this.createRestockOrdersProc = restock;

        SimpleJdbcCall reduceProductStock = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("reduce_product_stock")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlParameter("p_product_id", Types.BIGINT),
                        new SqlParameter("p_qty", Types.INTEGER)
                );
        reduceProductStock.compile();
        this.reduceProductStockProc = reduceProductStock;
    }

    public List<ProductDTO> getProductsAbovePrice(BigDecimal minPrice){
        MapSqlParameterSource in = new MapSqlParameterSource().addValue("min_price", minPrice);
        Map<String, Object> out = getProductsProc.execute(in);
        @SuppressWarnings("unchecked")
        List<ProductDTO> result = (List<ProductDTO>) out.get("products");
        return result != null ? result : Collections.emptyList();
    }

    public Integer countProductAbovePrice(BigDecimal minPrice){
        MapSqlParameterSource in = new MapSqlParameterSource().addValue("min_price", minPrice);
        Map<String, Object> out = countProductsProc.execute(in);
        Object countObj = out.get("total_count");
        return (countObj instanceof Number) ? ((Number) countObj).intValue() : 0;
    }

    public Integer increasePriceByInputPercentage(Integer percent){
        MapSqlParameterSource in = new MapSqlParameterSource().addValue("p_percent", percent);
        Map<String, Object> out = updatePriceByPercentProc.execute(in);
        Object result = out.get("p_percent");
        return (result instanceof Number) ? ((Number) result).intValue() : 0;
    }

    public Integer createRestockOrders(Integer threshold){
        try {
            MapSqlParameterSource in = new MapSqlParameterSource().addValue("p_threshold", threshold);
            Map<String, Object> out = createRestockOrdersProc.execute(in);
            Object result = out.get("p_inserted");
            return (result instanceof Number) ? ((Number) result).intValue() : 0;
        } catch (DataAccessException exception){
            String message = exception.getMostSpecificCause().toString();
            int errorCode = parseErrorCode(message);
            throw new ProductStockException(exception.getMessage(), errorCode);
        }
    }

    public void reduceProductStock(Long productId, Integer quantity){
        Map<String, Object> inputParams = new HashMap<>();
        inputParams.put("p_product_id", productId);
        inputParams.put("p_qty", quantity);
        MapSqlParameterSource in = new MapSqlParameterSource().addValues(inputParams);
        reduceProductStockProc.execute(in);
    }

    private int parseErrorCode(String message) {
        // Example message: "Quantity must be greater than zero; errno: 1001"
        if (message != null && message.matches(".*100\\d.*")) {
            return Integer.parseInt(message.replaceAll(".*?(100\\d).*", "$1"));
        }
        return -1;
    }
}
