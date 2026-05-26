package com.seha.aop;

import com.seha.aop.dao.AccountDAO;
import com.seha.aop.dao.MembershipDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AopLabs1Application {

	public static void main(String[] args) {
		SpringApplication.run(AopLabs1Application.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AccountDAO accountDao, MembershipDAO membershipDAO) {

		return runner -> {

			theBeforeAdvice(accountDao, membershipDAO);


		};
	}

	private void theBeforeAdvice(AccountDAO accountDao, MembershipDAO membershipDAO) {

		accountDao.addAccount(new Account("Edward","Teach"),true);
		accountDao.doWork();

		//System.out.println("******************--*********************--*******************-------");
		accountDao.setName("John");
		accountDao.setServiceCode("silver");
		System.out.println(accountDao.getName());
		System.out.println(accountDao.getServiceCode());
		//System.out.println("******************--*********************--*******************-------");



		//------

		System.out.println("-------------------------------------------------------------------");
		membershipDAO.addAccount();
		membershipDAO.sleep(8);

	}

}
