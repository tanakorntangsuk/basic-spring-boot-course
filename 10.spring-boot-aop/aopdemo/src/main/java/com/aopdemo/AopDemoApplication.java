package com.aopdemo;

import com.aopdemo.dao.AccountDAO;
import com.aopdemo.dao.MembershipDAO;
import com.aopdemo.service.TrafficFortuneService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class AopDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AopDemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner (AccountDAO accountDAO,
												MembershipDAO membershipDAO,
												TrafficFortuneService trafficFortuneService){
		return runner ->{

//			demoTheBeforeAdvice(accountDAO,membershipDAO);
//			demoTheAfterReturningAdvice(accountDAO);
//			demoTheAfterThrowingAdvice(accountDAO);
//			demoTheAfterAdvice(accountDAO);
//			demoTheAroundAdvice(trafficFortuneService);
//			demoTheAroundAdviceHandleException(trafficFortuneService);
			demoTheAroundAdviceRethrowException(trafficFortuneService);
		};
	}

	private void demoTheAroundAdviceRethrowException(TrafficFortuneService trafficFortuneService) {
		System.out.println("Main demoTheAroundAdviceRethrowException ");

		boolean tripWire = true; // ตั้งใจมให้เข้า Exception
		String data = trafficFortuneService.getFortune(tripWire);
		System.out.println("getFortune is: " + data);
	}

	private void demoTheAroundAdviceHandleException(TrafficFortuneService trafficFortuneService) {
		System.out.println("Main demoTheAroundAdviceHandleException ");

		boolean tripWire = true; // ถ้า tripWire = true → เปิดโหมดทำให้พัง ถ้า tripWire = false → ทำงานปกติ ไม่พัง
		String data = trafficFortuneService.getFortune(tripWire);
		System.out.println("getFortune is: " + data);
	}



	private void demoTheAroundAdvice(TrafficFortuneService trafficFortuneService) {
		System.out.println("Main สาธิตการนับเวลาในการรันแอป demoTheAroundAdvice ");
		String data = trafficFortuneService.getFortune();
		System.out.println("getFortune is: " + data);
	}


	private void demoTheAfterAdvice(AccountDAO accountDAO) {
		List<Account> accounts = null;
		try {
			//จำลองข้อยกเว้น โดยใช้ boolean
			boolean tripWire = false;
			accounts = accountDAO.findAccounts(tripWire);
		}
		catch (Exception exc){
			System.out.println("catch -> " + exc);
		}

		System.out.println("\n Main Program: demoTheAfterThrowingAdvice");
		System.out.println("###############################################");
		System.out.println(accounts);
	}


	private void demoTheAfterThrowingAdvice(AccountDAO accountDAO) {
		List<Account> accounts = null;
		try {
			//จำลองข้อยกเว้น โดยใช้ boolean
			boolean tripWire = true;
			accounts = accountDAO.findAccounts(tripWire);
		}
		catch (Exception exc){
			System.out.println("catch -> " + exc);
		}

		System.out.println("\n Main Program: demoTheAfterThrowingAdvice");
		System.out.println("###############################################");
		System.out.println(accounts);
	}


	private void demoTheAfterReturningAdvice(AccountDAO accountDAO) {
		List<Account> accounts = accountDAO.findAccounts();
		System.out.println("\n Main Program: demoTheAfterReturningAdvice");
		System.out.println("###############################################");
		System.out.println(accounts);
	}


	private void demoTheBeforeAdvice(AccountDAO accountDAO,MembershipDAO membershipDAO) {
		Account myAccount = new Account();
		myAccount.setName("golf");
		myAccount.setLevel("admin");
		accountDAO.addAccount(myAccount,true);
		accountDAO.doWork();

		accountDAO.setName("abc");
		accountDAO.setServiceCode("xyz");
		String name = accountDAO.getName();
		String code = accountDAO.getServiceCode();


		membershipDAO.addSillyMember();
		membershipDAO.goToSleep();
	}



}
