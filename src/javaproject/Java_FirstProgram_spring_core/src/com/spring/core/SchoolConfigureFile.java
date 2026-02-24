package com.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SchoolConfigureFile {
	@Bean
	public SchoolClass getSchool() {
		SchoolClass ss=new SchoolClass(student(),laibrary(),teacher(),"GHS");
		
		return ss;
		
	}
	@Bean
	public StudentClass student() {
		StudentClass sc=new StudentClass();
		sc.regno=121;
		sc.name="Isha";
		sc.sclass="8th";
		
		return sc;

	}
	@Bean
	public LaibraryClass laibrary() {
		LaibraryClass lc= new LaibraryClass();
		lc.bookid=222;
		lc.bookname="HappyLife";
		//lc.getStudent();
		
		return lc;
		
	}
	@Bean
	public TeacherClass teacher() {
		TeacherClass tc=new TeacherClass();
		tc.tname="Roopa";
		tc.subject="English";
		return tc;
		
	}
	

}
