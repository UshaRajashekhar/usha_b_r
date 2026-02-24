package com.java.spring.singletonpattern;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PropertiesTest {
public static void main(String[] args) {
	//ApplicationContext ac= new AnnotationConfigApplicationContext(PropertryClassConfig.class);
	//PropertiesClass pc= (PropertiesClass)ac.getBean("getInfo");
	//System.out.println(pc);
	
	ApplicationContext ap= new ClassPathXmlApplicationContext("prop.xml");
	PropertiesClass p = (PropertiesClass)ap.getBean("p");
	System.out.println(p);
}
}
