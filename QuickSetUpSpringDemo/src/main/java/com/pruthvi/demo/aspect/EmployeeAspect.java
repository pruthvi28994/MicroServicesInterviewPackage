package com.pruthvi.demo.aspect;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class EmployeeAspect {
	
	@Before("execution(* com.pruthvi.demo.service..*(..))")
    public void employeBeforeAspect(JoinPoint joinpoint) {
        System.out.println("Entered " + joinpoint.getSignature().getName() +
                           " with args " + Arrays.toString(joinpoint.getArgs()) +
                           " @ " + LocalDateTime.now());
    }

    @After("execution(* com.pruthvi.demo.service..*(..))")
    public void employeAfterAspect(JoinPoint joinpoint) {
        System.out.println("Exited " + joinpoint.getSignature().getName() +
                           " with args " + Arrays.toString(joinpoint.getArgs()) +
                           " @ " + LocalDateTime.now());
    }

}
