package com.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BankConfig {
	@Bean
	public ClassBank getBank() {
		ClassBank bank=new ClassBank();
		bank.accnum=12125005;
		bank.phnum=890110555;
		bank.name="usha";
		
		return bank;
	}

}
