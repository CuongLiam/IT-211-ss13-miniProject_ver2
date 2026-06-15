package com.example.employeemanagement.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.employeemanagement.controller..*(..))")
    public void logBeforeControllerMethod(org.aspectj.lang.JoinPoint joinPoint) {
        logger.info("AOP Before - Calling method: {}", joinPoint.getSignature().getName());
    }

    @AfterReturning(
            pointcut = "execution(* com.example.employeemanagement.service..*(..))",
            returning = "result"
    )
    public void logAfterReturningServiceMethod(Object result) {
        if (result != null) {
            logger.info("AOP AfterReturning - Service returned: {}", result);
        } else {
            logger.info("AOP AfterReturning - Service returned void/null");
        }
    }

    @Around("execution(* com.example.employeemanagement.controller..*(..))")
    public Object logControllerExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = proceedingJoinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        logger.info(
                "AOP Around - Method {} executed in {} ms",
                proceedingJoinPoint.getSignature().getName(),
                duration
        );

        return result;
    }
}