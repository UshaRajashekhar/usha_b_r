package com.usha.core.java.projects;

public class UserDetails {
	String name;
	int age;
	double balance;
	double wdamount;
	public UserDetails(String name,int age,double balance,double wdamount){
		this.name=name;
		this.age=age;
		this.balance=balance;
		this.wdamount=wdamount;
		
	}
	@Override
	public String toString() {
		return "UserDetails [name=" + name + ", age=" + age + ", balance=" + balance + ", wdamount=" + wdamount + "]";
	}
	
}
