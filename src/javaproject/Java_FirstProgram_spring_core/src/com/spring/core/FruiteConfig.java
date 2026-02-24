package com.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FruiteConfig {
	@Bean
	public FruiteMainClass getF() {
		return new FruiteMainClass( new ClassFruite(10, "Apple"));
		
	}
	
}


	
	


