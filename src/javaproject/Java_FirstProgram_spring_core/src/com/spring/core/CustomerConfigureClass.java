package com.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerConfigureClass {
	@Bean (name="c")
	public Customer getCustomer() {
		Customer c= new Customer();
		c.setCustomer_id(101);
		c.setCustomer_name("Kartik");
		return c;
	}
	
	@Bean
	public DelivaryAddress getDelivary() {
		DelivaryAddress da=new DelivaryAddress();
		da.setAddress_id(211);
		da.setAddress_id(111);
		da.setAddressLine1("Tumkur");
		da.setAddressLine2("Gokula Extenssion Tumkur");
		da.setDistrict("Tumkur");
		da.setState("Karnataka");
		da.setCountry("India");
		da.setPincode("572103");
		return  da;
	}
	
	@Bean
	public DelivaryAddress getDelivary1() {
		DelivaryAddress da=new DelivaryAddress();
		da.setAddress_id(311);
		da.setAddress_id(222);
		da.setAddressLine1("Sira");
		da.setAddressLine2("Ranganatha College");
		da.setDistrict("Tumkur");
		da.setState("Karnataka");
		da.setCountry("India");
		da.setPincode("515286");
		return  da;
	}
	
	
	@Bean
	public CustomerMainClass getMain() {
		CustomerMainClass cm=new CustomerMainClass();
		cm.setCustomer(getCustomer());
		
		return cm;
	}

}
