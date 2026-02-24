package com.spring.core;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import  com.spring.core.BankConfig;
public class BankTest {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(BankConfig.class);
		ClassBank cb= (ClassBank)context.getBean("getBank");
			System.out.println(cb);

	}

}
