package com.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CollegeTestClass {

	public static void main(String[] args) {
		//ApplicationContext context=new ClassPathXmlApplicationContext("com.spring.core.CollegeConfig");
		ApplicationContext context=new AnnotationConfigApplicationContext(CollegeConfig.class);
		CollegeSpring cp= (CollegeSpring)context.getBean("college");
		cp.getCollege();
	

	}

}
