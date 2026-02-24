package com.java.spring.singletonpattern;

import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PropertryClassConfig {
@Bean
public PropertiesClass getInfo() {
	PropertiesClass pc=new PropertiesClass();
	pc.setName("usha");
	pc.setPro(getP());
	return pc;
}
@Bean
public Properties getP() {
	Properties p= new Properties();
	p.setProperty("usha", "B.R");
	return p;
	
}
}
