package com.java.spring.singletonpattern;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuestionConfig {
	@Bean
	public List<String> getList(){
		List<String> list1=new ArrayList<>();
		list1.add("java ");
		list1.add("spring");
		list1.add("sql");
		return list1;
		
	}
	@Bean
	public Properties getProperties() {
		Properties p= new Properties();
		p.setProperty("java", "program language");
		p.setProperty("apple", "fruite");
		p.setProperty("black", "colour");
		return p;
	}
	

}
