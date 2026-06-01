package com.nit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.nit.sbean.AccountBalanceManager;

@Configuration
@ComponentScan(basePackages = {"com.nit.sbean"})
public class AppConfig {
	
	@Bean
	@Scope("singleton")
	public AccountBalanceManager getInstance() {
		return new AccountBalanceManager(5000);
	}

		
}
