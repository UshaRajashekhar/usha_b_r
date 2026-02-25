package com.may.java.core.oops;


class Employee{
	
	float salary=10000.00f;
}

class Programmer extends Employee{
	int bonus=2000;
	
}
public class InheritanceTest {
	
	public static void main(String[] args) {
		// can not super class object here.. create sub class object and call super class variable and method -- 
		// super class variables and methods inherits/derived to the sub class by default.
		Programmer p= new Programmer();
		System.out.println("Programmer salary is ::"+p.salary);
		System.out.println("Programmer bouns is ::"+p.bonus);
	}

}
