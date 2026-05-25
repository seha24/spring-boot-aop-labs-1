package com.seha.aop;

import com.seha.aop.dao.AccountDAO;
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
	public CommandLineRunner commandLineRunner(AccountDAO accountDao) {

		return runner -> {

			theBeforeAdvice(accountDao);


		};
	}

	private void theBeforeAdvice(AccountDAO accountDao) {

		accountDao.addAccount();
		accountDao.addAccount();
	}

}
