package com.example.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class MyAspect {

    @Pointcut("execution(* com.example..*(..))")
    public void methodValue(){}

    @Before("methodValue()")
    public void beforeMethod(JoinPoint joinPoint){
        System.out.println("Method: " + joinPoint.getSignature());
    }

    @AfterReturning(value = "methodValue", returning = "returnValue")
    public void returningMethod(JoinPoint joinPoint, Object returnValue) {
        System.out.println("Method: " + joinPoint.getSignature() + ", returnValue: " + String.valueOf(returnValue));
    }

    @AfterThrowing(value = "methodValue", throwing = "throwingValue")
    public void throwingMethod(JoinPoint joinPoint, Exception throwingValue) {
        System.out.println("Method: " + joinPoint.getSignature() + ", throwingValue: " + throwingValue.getMessage());
    }

}
