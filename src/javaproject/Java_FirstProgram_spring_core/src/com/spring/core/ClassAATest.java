package com.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClassAATest {
	public static void main(String[] args) {
		ApplicationContext c=new ClassPathXmlApplicationContext("aaclass.xml");
		ClassA aa=(ClassA)c.getBean("a");
		aa.printA();
		
		
		
	}

}
