package com.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class CustomerTestClass {
	public static void main(String[] args) {
		ApplicationContext context= new AnnotationConfigApplicationContext(CustomerConfigureClass.class);
		CustomerMainClass cmc= (CustomerMainClass)context.getBean("getMain");
		System.out.println(cmc);
	}

}
