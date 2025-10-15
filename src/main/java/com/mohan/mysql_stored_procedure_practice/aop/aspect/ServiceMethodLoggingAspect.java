package com.mohan.mysql_stored_procedure_practice.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ServiceMethodLoggingAspect {

    @Around("execution(public * com.mohan.mysql_stored_procedure_practice.service..*(..)) && !@annotation(com.mohan.mysql_stored_procedure_practice.aop.LogStoredProcedure)")
    public Object logServiceMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable {

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();
        Object[] args = joinPoint.getArgs();

        long startTime = System.currentTimeMillis();
        log.info("▶️ Executing method '{}.{}' with args={}", className, methodName, args);

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - startTime;

            log.info("✅ Completed method '{}.{}' in {} ms. Result={}",
                    className, methodName, duration, result);
            return result;
        } catch (Exception ex) {
            long duration = System.currentTimeMillis() - startTime;
            log.error("❌ Exception in method '{}.{}' after {} ms: {}",
                    className, methodName, duration, ex.getStackTrace());
            throw ex;
        }
    }
}
