package com.example.springaop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {



    /*

     * execution(* com.example.springaop.service.UserService.*(..)) -> Called Pointcut
     *
     * Means:
     *
     * execution(...)  -> method execution
     * *               -> any return type
     * UserService     -> target class
     * *               -> any method
     * (..)            -> any number of arguments
     *
     * So every method inside UserService will be intercepted.
     */
/// @Before -> Before Running all Business Methods in service execute/Run these
    @Before("execution(* com.example.springaop.service.UserService.*(..))")
    public void beforeAdvice(JoinPoint joinPoint) {
        System.out.println("AOP BEFORE");

        System.out.println("Method about to execute: " + joinPoint.getSignature().getName());
    }


/// @AfterReturning -> These Methods runs after sucessfull execution of the business Method
/// pointcut -> Which methods should Spring intercept(adress of the method)
    @AfterReturning(
            pointcut = "execution(* com.example.springaop.service.UserService.*(..))",
            returning = "result"
    )
    public void afterReturningAdvice(
            JoinPoint joinPoint,
            Object result
    ) {

        System.out.println("AOP AFTER RETURNING");

        System.out.println("Method returned: " + result);
    }


///  JoinPoint :- Contains details about the method being intercepted.
///  like Method Name, Arguments , Target Object , Class Name, Return Type Info
///  @AfterThrowing -> Run after Exception/Error Occurs
    @AfterThrowing(pointcut = "execution(* com.example.springaop.service.UserService.*(..))", throwing = "exception")
    public void afterThrowingAdvice(JoinPoint joinPoint, Exception exception) {

        System.out.println("AOP AFTER THROWING");

        System.out.println("Exception: " + exception.getMessage());
    }


 /// @After -> Executes ALWAYS after Business method finishes.
    @After("execution(* com.example.springaop.service.UserService.*(..))")
    public void afterAdvice(JoinPoint joinPoint) {

        System.out.println("AOP AFTER (finally)");

        System.out.println("Method completed: " + joinPoint.getSignature().getName());
    }



 /// @Around -> Most Powerful Advice ; Runs BEFORE and AFTER the Business Method
/* Special because it can:
    1. Execute code before method
    2. Execute code after method
    3. Modify method arguments
    4. Modify return value
    5. Prevent method execution completely

 ProceedingJoinPoint -> Only used only in  @Around &  is a special version of JoinPoint.
 It contains everything that JoinPoint + proceed() method.

 */
    @Around("execution(* com.example.springaop.service.UserService.*(..))")
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis(); // Record Start time
        System.out.println("AOP AROUND - Before Method");


        Object result = joinPoint.proceed(); // Executes Real(Actual) business method using proceed().

        long endTime = System.currentTimeMillis(); // Record End time

        System.out.println("AOP AROUND - After Method");

        System.out.println("Execution Time : " + (endTime - startTime) + " ms"); // Process Result(time businees method took to run)

        return result;
    }
}