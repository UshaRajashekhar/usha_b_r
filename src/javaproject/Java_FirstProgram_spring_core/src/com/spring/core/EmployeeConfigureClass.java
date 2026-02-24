package com.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.spring.core.SpringEmployeeClass;

@Configuration
public class EmployeeConfigureClass {
	@Bean
	public SpringEmployeeClass empproject() {
		return new SpringEmployeeClass(1,"usha","tumkur");
		
		
		
		
		
	}

}
