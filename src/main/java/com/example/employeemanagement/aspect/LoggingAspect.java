package com.example.employeemanagement.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* com.example.employeemanagement.controller..*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        log.info("AOP Before - Calling method: {}", joinPoint.getSignature().getName());
    }

    @AfterReturning(
            pointcut = "execution(* com.example.employeemanagement.service..*(..))",
            returning = "result"
    )
    public void logAfterReturningServiceMethod(Object result) {
        if (result != null) {
            log.info("AOP AfterReturning - Service returned: {}", result);
        } else {
            log.info("AOP AfterReturning - Service returned void/null");
        }
    }

    @Around("execution(* com.example.employeemanagement.controller..*(..))")
    public Object logControllerExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = proceedingJoinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        log.info(
                "AOP Around - Method {} executed in {} ms",
                proceedingJoinPoint.getSignature().getName(),
                duration
        );

        return result;
    }
}