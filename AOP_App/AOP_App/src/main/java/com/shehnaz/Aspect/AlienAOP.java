package com.shehnaz.Aspect;





import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.LocalTime;



@Aspect
@Component
public class AlienAOP {
    @Before(value ="execution(* com.shehnaz.controller.AlienController.*(..))")
    public void beforeAdvice(JoinPoint joinpoint){
        System.out.println("Before Method: "+ joinpoint.getSignature() +"at" + LocalTime.now());
    }
    @After(value= "execution(* com.shehnaz.controller.AlienController.*(..))")
    public void afterAdvice(JoinPoint joinPoint)
    {
        System.out.println("after method: " + joinPoint.getSignature()+ " at "+ LocalTime.now());
    }
    @Before(value= "execution(* com.shehnaz.service.*.*(..))")
    public void beforeAdviceService(JoinPoint joinPoint)
    {
        System.out.println("before method Service: " + joinPoint.getSignature()+ " at "+ LocalTime.now());
    }

    @After(value= "execution(* com.shehnaz.service.*.*(..))")
    public void afterAdviceService(JoinPoint joinPoint)
    {
        System.out.println("after method Service: " + joinPoint.getSignature()+ " at "+ LocalTime.now());
    }

}
