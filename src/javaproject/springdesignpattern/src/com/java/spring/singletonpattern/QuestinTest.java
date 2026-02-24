package com.java.spring.singletonpattern;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class QuestinTest {

	public static void main(String[] args) {
		//ApplicationContext context=new ClassPathXmlApplicationContext("question.xml");
	//	QuestionClassDI  qc=  (QuestionClassDI) context.getBean("q");
	//	qc.getDetails();
		ApplicationContext ac=new AnnotationConfigApplicationContext(QuestionConfig.class);
		QuestionClassDI qc=(QuestionClassDI)ac.getBean("getProperties");
		qc.getDetails();

	}

}
