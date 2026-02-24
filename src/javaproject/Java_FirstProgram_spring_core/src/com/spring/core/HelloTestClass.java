package com.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class HelloTestClass {
	public static void main(String[] args) {
		ApplicationContext context= new ClassPathXmlApplicationContext("hello.xml");
		Hello h=(Hello)context.getBean("hello");
		h.show();
				
	}

}
