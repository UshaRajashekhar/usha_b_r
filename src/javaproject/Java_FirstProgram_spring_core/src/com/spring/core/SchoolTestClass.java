package com.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SchoolTestClass {

	public static void main(String[] args) {
		ApplicationContext context= new ClassPathXmlApplicationContext("school.xml");
		SchoolClass sc = (SchoolClass)context.getBean("school");
		sc.getSchoolDetails();

		
		/*
		 * ApplicationContext cn= new
		 * AnnotationConfigApplicationContext(SchoolConfigureFile.class); SchoolClass
		 * s=(SchoolClass)cn.getBean("getSchool"); //s.getSchoolDetails();
		 * s.getSchoolDetails();
		 */
	}

}
