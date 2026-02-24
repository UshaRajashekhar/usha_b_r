package com.spring.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class CollegeSpring {
	String clgname;
	
	@Autowired //Field Injection - automatically  setter Injection.
	StudentSpring std;
	
	@Autowired
	@Qualifier("student2")
	StudentSpring student;
	@Autowired
	@Qualifier("student3")
	StudentSpring s;


	public CollegeSpring(String clgname) {
		super();
		this.clgname = clgname;
	}

	

	public void getCollege() {
		System.out.println("clgname= " + clgname + " Student 1: = " + std + " Student 2:: " +student +"Student 3:"+s);
		// System.out.println( " std= " + std );
		std.toString();
	}

}
