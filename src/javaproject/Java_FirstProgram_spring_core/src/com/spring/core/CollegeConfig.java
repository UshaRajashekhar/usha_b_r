package com.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class CollegeConfig {
	
	
	@Bean
	public CollegeSpring college() {
		return new CollegeSpring("cit");
		
	}
	

	@Bean
	public   StudentSpring std() {
		//StudentSpring ss=new StudentSpring(111, "sone", "Gubbi");
		StudentSpring se=new StudentSpring();
		se.setRegno(111);
		se.setName("Shashi");
		se.setAddress("Tumkur");
		return se;
		
	}
	@Bean
	public   StudentSpring std1() {
		//StudentSpring ss=new StudentSpring(111, "sone", "Gubbi");
		StudentSpring ss=new StudentSpring();
		ss.setRegno(1);
		ss.setName("usha");
		ss.setAddress("Banglore");
		
		return ss;
		
	}
	@Bean(name="student2")
	public StudentSpring  getStudent() {
		//return new StudentSpring(222, "sTwo", "Tumkur");
		StudentSpring sp=new StudentSpring();
		sp.setRegno(2);
		sp.setName("Anusha");
		sp.setAddress("Tumkur");
		return sp;
	}
	
	@Bean(name="student3")
	public StudentSpring  s() {
	//	return new StudentSpring(333, "Sthree", "Banglore");
		StudentSpring sps=new StudentSpring();
		sps.setRegno(3);
		sps.setName("Isha");
		sps.setAddress("Mysore");
		return sps;
	}

}
