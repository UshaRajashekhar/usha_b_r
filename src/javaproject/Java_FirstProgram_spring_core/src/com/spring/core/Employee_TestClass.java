package com.spring.core;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Employee_TestClass {
	public static void main(String[] args) {
		ApplicationContext apc= new ClassPathXmlApplicationContext("employeespring.xml");
		SpringEmployeeClass sec=(SpringEmployeeClass)apc.getBean("emp");
		System.out.println("Objecti is :: "+sec);
		sec.dsiplay();
	/*	ApplicationContext context= new AnnotationConfigApplicationContext(EmployeeConfigureClass.class);
		SpringEmployeeClass sec=(SpringEmployeeClass)context.getBean("empproject");
		sec.dsiplay();*/
	}

}
