package com.spring.core;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ProjectConfigure {
	public static void main(String[] args) {
		ApplicationContext  context=new ClassPathXmlApplicationContext("application-context.xml");
		FirstProgram p=(FirstProgram) context.getBean("project");
		p.show();
		
	}

		
		
		
		

}
