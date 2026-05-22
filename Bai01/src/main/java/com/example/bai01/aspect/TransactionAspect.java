package com.example.bai01.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionAspect {

    @Around("execution(* com.example.bai01.service.*.*(..))")
    public Object processTimingMethod(ProceedingJoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();

        Object rs;

        try {
            rs = joinPoint.proceed();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

        long endTime = System.currentTimeMillis();

        System.out.println(
                "[LOG] " + methodName +
                        " chạy trong " +
                        (endTime - startTime) + " ms"
        );

        return rs;
    }
}