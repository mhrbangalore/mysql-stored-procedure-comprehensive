package com.mohan.mysql_stored_procedure_practice.exception;

public class ProductStockException extends RuntimeException{

    private final int errorCode;

    public ProductStockException(String message, int errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return errorCode;
    }
}
