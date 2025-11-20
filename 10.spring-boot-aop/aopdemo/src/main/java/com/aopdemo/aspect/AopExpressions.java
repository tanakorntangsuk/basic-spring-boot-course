package com.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class AopExpressions {

    //ประกาศจุดดัก (Pointcut) ไว้ที่เดียว
    // pointcut package dao
    @Pointcut("execution(* com.aopdemo.dao.*.*(..))") //ให้ดักก่อนทุกคลาส ทุกเมธอด + Parameter ใดๆ ใน package dao
    public void forDaoPackage(){}

    // pointcut เมธอด getter
    @Pointcut("execution(* com.aopdemo.dao.*.get*(..))")
    public void getter(){}

    // pointcut เมธอด setter
    @Pointcut("execution(* com.aopdemo.dao.*.set*(..))")
    public void setter(){}

    // combining Pointcuts
    @Pointcut("forDaoPackage() && !(getter() || setter())")
    public void forDaoPackageNoGetterAndSetter(){}
}
