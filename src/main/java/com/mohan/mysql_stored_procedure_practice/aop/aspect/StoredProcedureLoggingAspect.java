package com.mohan.mysql_stored_procedure_practice.aop.aspect;

import com.mohan.mysql_stored_procedure_practice.aop.LogStoredProcedure;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
@Component
public class StoredProcedureLoggingAspect {

    @Around("@annotation(com.mohan.mysql_stored_procedure_practice.aop.LogStoredProcedure)")
    public Object logStoredProcedureExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        LogStoredProcedure annotation = signature.getMethod().getAnnotation(LogStoredProcedure.class);

        String procedureName = annotation.value();
        String methodName = signature.getDeclaringType().getSimpleName() + "." + signature.getName();
        Object[] args = joinPoint.getArgs();

        long startTime = System.currentTimeMillis();

        log.info("▶️ Executing stored procedure '{}' in method '{}' with args={}",
                procedureName, methodName, args);

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - startTime;

            log.info("✅ Completed stored procedure '{}' in {} ms. Result={}",
                    procedureName, duration, result);

            return result;
        } catch (Exception ex) {
            long duration = System.currentTimeMillis() - startTime;
            log.error("❌ Error executing stored procedure '{}' after {} ms: {}",
                    procedureName, duration, ex.getMessage(), ex);
            throw ex;
        }
    }

}
