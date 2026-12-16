package me.adityasaraswat.logging;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Logging {

    @Before("execution(public void me.adityasaraswat.service.UserService.logIn())")
    public void loggingAdvice1(){
        System.out.println("Before advice for logIn is executed");
    }

    @After("execution(public void me.adityasaraswat.service.UserService.logIn())")
    public void loggingAdvice2() {
        System.out.println("Running after advice for logIn is executed");
    }

    @Around("execution(public void me.adityasaraswat.service.UserService.logIn())")
    public void loggingAdvice3(){
        System.out.println("Before and After invoking advice for logIn is executed");
    }

    @AfterThrowing("execution(public void me.adityasaraswat.service.UserService.logIn())")
    public void loggingAdvice4(){
        System.out.println("Exception thrown in logOut method");
    }

    @AfterReturning("execution(public void me.adityasaraswat.service.UserService.logIn())")
    public void loggingAdvice5(){
        System.out.println("After returning advice for logOut is executed");
    }

    @Pointcut("execution(public * me.adityasaraswat.service.UserService.*(..))")
    public void pointCut(){}

    @Before("pointCut()")
    public void loggingAdvice6(){
        System.out.println("Before advice using pointcut is executed");
    }
}
