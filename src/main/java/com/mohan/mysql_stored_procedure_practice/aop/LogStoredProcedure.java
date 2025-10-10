package com.mohan.mysql_stored_procedure_practice.aop;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogStoredProcedure {

    String value();

}
