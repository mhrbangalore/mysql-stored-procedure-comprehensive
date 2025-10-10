package com.mohan.mysql_stored_procedure_practice.model;

import java.time.Instant;

public record ApiResponse<T>(String message, T data, Instant timestamp, int status) {
}
