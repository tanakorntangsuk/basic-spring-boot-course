package com.aopdemo.aspect;

import com.aopdemo.Account;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
@Order(2)
public class MyDemoLoggingAspect {

/** Before คือการดักให้ทำสิ่งนี้ก่อนที่จะเรียกเมธอดเป้าหมาย **/
//     @Before("execution(public void addAccount())") //ให้ดักก่อนเมธอด addAccount() จะใช้งาน
//     @Before("execution(public void com.aopdemo.dao.AccountDAO.addAccount())") //เจาะจงให้ดักก่อนที่ AccountDAO.addAccount() ทำงาน
//     @Before("execution(public void add*())") //ให้ดักก่อนเมธอดทุกตัวที่ขึ้นต้นด้วย add
//     @Before("execution(void add*())") //ให้ดักก่อนเมธอดทุกตัวที่ขึ้นต้นด้วย add และส่งคืนเป็น void
//     @Before("execution(* add*(com.aopdemo.Account))") //ให้ดักก่อนเมธอดทุกตัวที่ขึ้นต้นด้วย add และส่งคืนเป็นอะไรก็ได้ + Parameter Account
//     @Before("execution(* add*(com.aopdemo.Account,..))") //ให้ดักก่อนเมธอดทุกตัวที่ขึ้นต้นด้วย add และส่งคืนเป็นอะไรก็ได้ + Parameter Account และ Parameter ใดๆ
//     @Before("execution(* add*(..))") //ให้ดักก่อนเมธอดทุกตัวที่ขึ้นต้นด้วย add และส่งคืนเป็นอะไรก็ได้ + Parameter ใดๆ

     @Before("com.aopdemo.aspect.AopExpressions.forDaoPackageNoGetterAndSetter()") // ดึงจาก Pointcut
    public void beforeAddAccountAdvice(JoinPoint joinPoint) { //AOP กำหนดให้ joinPoint คือ ตัวกลางแทนเมธอดค่าจริง
         System.out.println("================ beforeAddAccountAdvice ================");

         // การดูค่าทุกค่าในเมธอด ว่ามี argument อะไรถูกส่งเข้ามาบ้าง
         // แสดง MethodSignature
         MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
         System.out.println("Method : " + methodSignature);
         // อ่านค่าใน อาร์กิวเมนต์เมธธอด
         Object[] args = joinPoint.getArgs(); //get args

         for (Object tempArg : args){ // loop เพื่อดูทีละ arg
             System.out.println(tempArg);

             //เช็คว่า tempArg เป็นชนิด Account ไหม
             if(tempArg instanceof Account account){
                 System.out.println("account name: " + account.getName()); //ถ้าใช่แสดง
                 System.out.println("account level: " + account.getLevel()); //ถ้าใช่แสดง
             }
         }
     }

/** AfterReturning ทำงาน หลังจากเมธอดทำงานเสร็จ และมีการ return ผลลัพธ์ปกติ (ไม่มี error) **/
    //add @AfterReturning
    @AfterReturning(
            pointcut = "execution(* com.aopdemo.dao.AccountDAO.findAccounts(..))",
            returning = "result") // เมธอดจริง return อะไร → result จะแสดงสิ่งนั้นเลย
    public void afterReturningFindAccountAdvice(JoinPoint joinPoint, List<Account> result) {

        // แสดง MethodSignature แบบ ShortString
        String method = joinPoint.getSignature().toShortString();
        System.out.println("=====> Executing @AfterReturning on Method : " + method);

        // print result
        System.out.println("result is: " + result);

        // แก้ไขข้อมูลก่อนส่ง
        convertAccountNameToUpperCase(result);
        System.out.println("result is: " + result);
    }
    // NameToUpperCase
    private void convertAccountNameToUpperCase(List<Account> result) {
        for(Account account : result){
            String upperName = account.getName().toUpperCase();

            account.setName(upperName);
        }
    }

/** AfterThrowing ทำงาน หลังจากเมธอดทำงานเสร็จ และ ผลลัพธ์ ต้องเป็น exception ข้อยกเว้น )
 * Advice ที่ทำงานเมื่อเมธอด “โยน Exception ออกมา”
 * ง่ายๆ คือ ถ้าเมธอดเกิด error → AOP จะจับให้ แล้วทำอะไรก็ได้ เช่น Log **/

    @AfterThrowing(
            pointcut = "execution(* com.aopdemo.dao.AccountDAO.findAccounts(..))",
            throwing = "exc")
    public void afterThrowingFindAccountAdvice(JoinPoint joinPoint, Throwable exc){

        // แสดง MethodSignature แบบ ShortString
        String method = joinPoint.getSignature().toShortString();
        System.out.println("=====> Executing @AfterThrowing on Method : " + method);
        // log the exception
        System.out.println(">>> มีข้อผิดพลาดเกิดขึ้น: " + exc);
    }

/** After ทำงาน หลังจากเมธอดทำงานเสร็จ ไม่ว่าผลลัพธ์เป็นอะไรก็ตาม **/

    @After("execution(* com.aopdemo.dao.AccountDAO.findAccounts(..))")
    public void afterFinallyFindAccountAdvice(JoinPoint joinPoint){

        // แสดง MethodSignature แบบ ShortString
        String method = joinPoint.getSignature().toShortString();
        System.out.println("=====> Executing @After(finally) on Method : " + method);

    }
/** Around ทำงาน ทั้งก่อน และ หลังจากเมธอดทำงานเสร็จ **/
    @Around("execution(* com.aopdemo.service.*.getFortune(..))")
    public Object aroundGetFortune (ProceedingJoinPoint proceedingJoinPoint) throws Throwable {

        // แสดง MethodSignature แบบ ShortString
        String method = proceedingJoinPoint.getSignature().toShortString();
        System.out.println("=====> Executing @Around on Method : " + method);

        // จับเวลาเริ่มต้นก่อนที่เมธอดจริงจะถูกเรียกใช้งาน
//        long being = System.currentTimeMillis();
        long being = System.nanoTime();

        //เรียกใช้ service จำลองที่ใช้เวลานาน (delay 5 วินาที)
        Object result = null;
        try {
            proceedingJoinPoint.proceed();
        }
        catch (Exception exc){
            System.out.println("จัดการกับ Exception -> " + exc.getMessage()); //จัดการกับ Exception
            // rethrow exception
            throw exc; //ส่ง Exception กลับไป
        }

        // จับเวลาหลังเมธอดทำงานเสร็จ
//        long end = System.currentTimeMillis();
        long end = System.nanoTime();

        // นำเวลา 2 ช่วง มาหักกัน = ระยะเวลาในการรัน
        long duration = end - being;

        System.out.println("\n =====> duration:  " + duration + " nanoseconds");

        // ส่งผลลัพธ์ของเมธอดจริงกลับไป
        return result ;
    }
}
