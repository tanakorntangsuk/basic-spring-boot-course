package com.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class MyApiAnalyticsAspect {

    //Before
    @Before("com.aopdemo.aspect.AopExpressions.forDaoPackageNoGetterAndSetter()")
    public void performApiAnalytics(){
        System.out.println("================ performApiAnalytics ================");
    }
}
