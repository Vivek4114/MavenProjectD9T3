package com.nit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.AccountBalanceManager;
import com.nit.sbean.TransactionService;

public class DisplayScope {
	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		TransactionService bean1 = ctx.getBean("transactionService", TransactionService.class);
		TransactionService bean2 = ctx.getBean("transactionService", TransactionService.class);
		TransactionService bean3 = ctx.getBean("transactionService", TransactionService.class);
		AccountBalanceManager bean4 = ctx.getBean(AccountBalanceManager.class);
		AccountBalanceManager bean5 = ctx.getBean(AccountBalanceManager.class);
		AccountBalanceManager bean6 = ctx.getBean(AccountBalanceManager.class);
	
		
		System.out.println(bean1.hashCode());
		System.out.println(bean2.hashCode());
		System.out.println(bean3.hashCode());
		System.out.println("---------------------------------");
		System.out.println(bean4.hashCode());
		System.out.println(bean5.hashCode());
		System.out.println(bean6.hashCode());
	System.out.println("============================================================");
		 
		
		bean1.processTransaction("Deposite", 2000);
		bean1.processTransaction("WITHDRAW", 2000);
	 
		System.out.println("balance is : "+bean4.getBalance());
		System.out.println("balance is : "+bean6.getBalance());
		System.out.println("balance is : "+bean5.getBalance());
	
		
		
	}

}
