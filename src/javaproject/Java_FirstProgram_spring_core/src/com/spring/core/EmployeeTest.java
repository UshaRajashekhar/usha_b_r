package com.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeeTest {

	public static void main(String[] args) {
		ApplicationContext context= new ClassPathXmlApplicationContext("employee.xml");
		Employee emp=(Employee)context.getBean("emp");
		System.out.println(emp);

	}

}
