package com.mohan.mysql_stored_procedure_practice.exception;

import com.mohan.mysql_stored_procedure_practice.model.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.exception.JDBCConnectionException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<ProblemDetail>> handleInvalidInputErrors(IllegalArgumentException ex){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                "Illegal argument");
        problemDetail.setProperty("Description", ex.getLocalizedMessage());
        return ResponseEntity.badRequest().body(
                new ApiResponse<>("Illegal Argument", problemDetail, Instant.now(), HttpStatus.BAD_REQUEST.value())
        );
    }

    @ExceptionHandler(DataAccessResourceFailureException.class)
    public ResponseEntity<ApiResponse<ProblemDetail>> handleDBDown(DataAccessResourceFailureException ex){
        String traceId = UUID.randomUUID().toString();
        log.info("Trace ID: {} | DataAccess Error encountered: {}",
                traceId, ex.getMostSpecificCause().toString());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE,
                "Database is temporarily unavailable");
        problemDetail.setProperty("traceId", traceId);
        return ResponseEntity.internalServerError().body(
                new ApiResponse<>("Database unavailable", problemDetail,
                        Instant.now(), HttpStatus.SERVICE_UNAVAILABLE.value())
        );
    }

    @ExceptionHandler(ProductStockException.class)
    public ResponseEntity<ApiResponse<ProblemDetail>> handleProductStockErrors(ProductStockException ex){
        String traceId = UUID.randomUUID().toString();
        log.info("Trace ID: {} | Product Stock Exception encountered: {}",traceId, ex.getMessage());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                ex.getMessage());
        problemDetail.setProperty("traceId", traceId);
        return ResponseEntity.internalServerError().body(
                new ApiResponse<>("SQL Error encountered", problemDetail,
                        Instant.now(), HttpStatus.BAD_REQUEST.value())
        );
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ApiResponse<ProblemDetail>> handleSQLErrors(DataAccessException ex){
        String traceId = UUID.randomUUID().toString();
        log.info("Trace ID: {} | SQL Error encountered: {}",
                traceId, ex.getMostSpecificCause().toString());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                ex.getMostSpecificCause().toString());
        problemDetail.setProperty("traceId", traceId);
        return ResponseEntity.internalServerError().body(
                new ApiResponse<>("SQL Error encountered", problemDetail,
                        Instant.now(), HttpStatus.BAD_REQUEST.value())
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<ProblemDetail>> handleValidationResponse(MethodArgumentNotValidException ex){
        Map<String, String> validationErrors = new HashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()){
            validationErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                "Validation failed for one or more details");

        problemDetail.setProperty("errors", validationErrors);

        return new ResponseEntity<>(new ApiResponse<>("Validation Error",
                problemDetail,
                Instant.now(),
                HttpStatus.BAD_REQUEST.value()), HttpStatus.BAD_REQUEST);
    }
}
