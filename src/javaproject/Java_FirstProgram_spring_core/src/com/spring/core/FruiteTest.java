package com.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class FruiteTest {

	public static void main(String[] args) {
	
		ApplicationContext context= new AnnotationConfigApplicationContext(FruiteConfig.class);
		FruiteMainClass fmc = (FruiteMainClass)context.getBean("getF");
		fmc.getMain();
		/*ApplicationContext cn= new ClassPathXmlApplicationContext("Fruite.xml");
		FruiteMainClass f= (FruiteMainClass)cn.getBean("m");
		f.getMain();
		*/
	}

}
