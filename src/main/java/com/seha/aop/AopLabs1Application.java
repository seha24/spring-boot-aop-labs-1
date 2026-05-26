package com.seha.aop;

import com.seha.aop.dao.AccountDAO;
import com.seha.aop.dao.MembershipDAO;
import com.seha.aop.service.TrafficFortuneService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class AopLabs1Application {

	public static void main(String[] args) {
		SpringApplication.run(AopLabs1Application.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AccountDAO accountDao,
	                                           MembershipDAO membershipDAO,
	                                           TrafficFortuneService trafficFortuneService) {

		return runner -> {

			//theBeforeAdvice(accountDao, membershipDAO);
			//theAfterReturningAdvice(accountDao);

			//theAfterThrowingAdvice(accountDao);

			//theAfterAdvice(accountDao);


			//theAroundAdvice(accountDao, trafficFortuneService);
			//theAroundAdviceHandleException(trafficFortuneService);
			theAroundAdviceRethrowException(trafficFortuneService);


		};
	}

	private void theAroundAdviceRethrowException(TrafficFortuneService trafficFortuneService) {

		System.out.println("\n\n ================= main program  theAroundAdviceRethrowException ==================");
		System.out.println("calling getFortune()");

		boolean exceptionTrigger = true;

		try {
			String data1 = trafficFortuneService.getFortune(exceptionTrigger);
			System.out.println(data1);

		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}

	}

	private void theAroundAdviceHandleException(TrafficFortuneService trafficFortuneService) {

		System.out.println("\n\n ================= main program  theAroundAdviceHandleException ==================");
		System.out.println("calling getFortune()");

		boolean exceptionTrigger = true;

		String data1 = trafficFortuneService.getFortune(exceptionTrigger);
		System.out.println(data1);

	}

	private void theAroundAdvice(AccountDAO accountDao, TrafficFortuneService trafficFortuneService) {

		System.out.println("\n\n ================= main program  theAroundAdvice ==================");
		System.out.println("calling getFortune()");
		String data1 = trafficFortuneService.getFortune();
		System.out.println(data1);

	}

	private void theAfterAdvice(AccountDAO accountDao) {

		//call method to find the accounts
		List<Account> accounts1 = null;
		try {
			//boolean exceptionTrigger = true;
			boolean exceptionTrigger = false;
			accounts1 = accountDao.findAccounts(exceptionTrigger);
		} catch (Exception e) {
			System.out.println("\n\n ================= main program, caught exception:" + e + "==================");
		}

		//display the accounts
		System.out.println("\n\n ================= main program  theAfterAdvice ==================");
		System.out.println(accounts1);
		System.out.println("================= main program  theAfterAdvice ==================\n\n ");

	}

	private void theAfterThrowingAdvice(AccountDAO accountDao) {
		//call method to find the accounts
		List<Account> accounts1 = null;
		try {
			boolean exceptionTrigger = true;
			accounts1 = accountDao.findAccounts(exceptionTrigger);
		} catch (Exception e) {
			System.out.println("\n\n ================= main program, caught exception:" + e + "==================");
		}

		//display the accounts
		System.out.println("\n\n ================= main program  theAfterThrowingAdvice ==================");
		System.out.println(accounts1);
		System.out.println("================= main program  theAfterThrowingAdvice ==================\n\n ");

	}

	private void theAfterReturningAdvice(AccountDAO accountDao) {

		//call method to find the accounts
		List<Account> accounts1 = accountDao.findAccounts();

		//display the accounts
		System.out.println("\n\n ================= main program  theAfterReturningAdvice ==================");
		System.out.println(accounts1);
		System.out.println("================= main program  theAfterReturningAdvice ==================\n\n ");
	}

	private void theBeforeAdvice(AccountDAO accountDao, MembershipDAO membershipDAO) {

		accountDao.addAccount(new Account("Edward","Teach"),true);
		accountDao.doWork();

		//System.out.println("******************--*********************--*******************-------");
		//accountDao.setName("John");
		//accountDao.setServiceCode("silver");
		System.out.println(accountDao.getName());
		System.out.println(accountDao.getServiceCode());
		//System.out.println("******************--*********************--*******************-------");



		//------

		System.out.println("-------------------------------------------------------------------");
		membershipDAO.addAccount();
		membershipDAO.sleep(8);

	}

}
