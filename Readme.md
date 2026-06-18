# Spring Boot AOP Learning Project

A beginner-friendly Spring Boot project demonstrating the fundamentals of **Aspect-Oriented Programming (AOP)** using Spring AOP.

This project was created to understand:

* What AOP is
* Why AOP is used
* How Spring AOP works internally
* `@Aspect`
* `@Before`
* `@After`
* `@AfterReturning`
* `@AfterThrowing`
* `@Around`
* `JoinPoint`
* `ProceedingJoinPoint`
* Pointcuts
* Spring AOP Execution Flow

---

# Project Goal

The purpose of this project is educational.

Instead of implementing complex business logic, this project focuses on understanding how Spring AOP intercepts method execution and allows us to execute additional logic before, after, and around business methods.

---

# What is AOP?

AOP stands for **Aspect-Oriented Programming**.

AOP helps separate **cross-cutting concerns** from business logic.

Examples of cross-cutting concerns:

* Logging
* Security
* Auditing
* Performance Monitoring
* Exception Tracking
* Transaction Management

Without AOP:

```java
public String registerUser(String name) {

    System.out.println("Method Started");

    String result = "User Registered : " + name;

    System.out.println("Method Finished");

    return result;
}
```

The same logging code would have to be written inside every method.

With AOP:

```java
@Before(...)
public void logBefore() {
    System.out.println("Method Started");
}
```

The logic is written once and automatically applied to multiple methods.

---

# Technologies Used

* Java 17+
* Spring Boot
* Spring AOP
* Maven
* IntelliJ IDEA

---

# Project Structure

```text
src/main/java
|
+-- com.example.springaop
    |
    +-- SpringAopApplication.java
    |
    +-- controller
    |     |
    |     +-- UserController.java
    |
    +-- service
    |     |
    |     +-- UserService.java
    |
    +-- aspect
          |
          +-- LoggingAspect.java
```

---

# Dependency

Add Spring AOP starter dependency:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-aop</artifactId>
</dependency>
```

---

# Application Flow

User calls:

```text
GET /register
```

Controller:

```java
userService.registerUser("John");
```

Spring intercepts the method call and executes Aspect methods according to the configured advice.

---

# AOP Execution Flow

Successful Execution:

```text
@Around (Before)

@Before

Business Method

@AfterReturning

@After

@Around (After)
```

---

Exception Flow:

```text
@Around (Before)

@Before

Business Method

Exception Occurs

@AfterThrowing

@After
```

---

# Important Concepts

## Aspect

An Aspect contains cross-cutting logic.

Example:

```java
@Aspect
@Component
public class LoggingAspect {
}
```

Examples:

* Logging Aspect
* Security Aspect
* Audit Aspect
* Monitoring Aspect

---

## Advice

Advice is a method inside an Aspect.

Example:

```java
@Before(...)
public void beforeAdvice() {
}
```

Think:

```text
Aspect = Class

Advice = Method Inside Aspect
```

---

## JoinPoint

JoinPoint provides information about the intercepted method.

Example:

```java
@Before(...)
public void beforeAdvice(
        JoinPoint joinPoint
)
```

Information available:

### Method Name

```java
joinPoint.getSignature().getName();
```

### Method Arguments

```java
joinPoint.getArgs();
```

### Target Object

```java
joinPoint.getTarget();
```

### Class Name

```java
joinPoint.getTarget()
         .getClass()
         .getSimpleName();
```

Think:

```text
JoinPoint = Information About The Method Being Intercepted
```

---

## Pointcut

Pointcut defines which methods should be intercepted.

Example:

```java
execution(* com.example.springaop.service.UserService.*(..))
```

Meaning:

```text
execution(...) -> Method Execution

* -> Any Return Type

UserService -> Target Class

* -> Any Method Name

(..) -> Any Number Of Arguments
```

---

## ProceedingJoinPoint

Special version of JoinPoint used with `@Around`.

Think:

```text
ProceedingJoinPoint
=
JoinPoint
+
proceed()
```

Example:

```java
Object result = joinPoint.proceed();
```

Meaning:

```text
Execute Actual Business Method Now
```

Without:

```java
joinPoint.proceed();
```

the original business method will never execute.

---

# AOP Annotations Covered

## @Aspect

Marks a class as an Aspect.

```java
@Aspect
@Component
public class LoggingAspect {
}
```

---

## @Before

Runs before the target method.

```java
@Before(...)
```

---

## @AfterReturning

Runs after successful execution.

```java
@AfterReturning(...)
```

Only executes if no exception occurs.

---

## @AfterThrowing

Runs when an exception occurs.

```java
@AfterThrowing(...)
```

---

## @After

Runs after method completion.

Similar to:

```java
finally
```

block.

Executes whether the method succeeds or fails.

---

## @Around

Most powerful advice.

Capabilities:

* Run before method
* Run after method
* Modify arguments
* Modify return values
* Stop method execution
* Measure execution time

Example:

```java
@Around(...)
public Object aroundAdvice(
        ProceedingJoinPoint joinPoint
)
```

---

# Sample Output

Successful Request:

```text
AOP AROUND - Before Method

AOP BEFORE

Method about to execute: registerUser

Inside registerUser() business logic

AOP AFTER RETURNING

Method returned: User Registered : John

AOP AFTER (finally)

Method completed: registerUser

AOP AROUND - After Method

Execution Time : 5 ms
```

---

# Endpoint

## Register User

```http
GET /register
```

Response:

```text
User Registered : John
```

---

# Learning Outcomes

After completing this project, you should understand:

* Why AOP exists
* Problems solved by AOP
* Difference between business logic and cross-cutting concerns
* How Spring AOP creates proxies
* How advice execution works
* Pointcut expressions
* JoinPoint usage
* ProceedingJoinPoint usage
* Exception handling in AOP
* Execution flow of Spring AOP

---

# Future Improvements

Possible extensions:

* Custom Annotation Based AOP
* Audit Logging Aspect
* Role Based Authorization Aspect
* API Request Tracking
* Performance Monitoring
* Database Query Logging
* Method Execution Statistics
* Centralized Exception Tracking

---

# Author

Created as a learning project for understanding Spring Boot AOP fundamentals and commonly used Aspect annotations.

---

# License

This project is intended for educational and learning purposes.
