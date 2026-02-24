package com.usha.java.precticeprogram;

class Fruites{
	public  void m1() {
		//super();//cte
		System.out.println("fruites class");
	}
}
class Banana extends Fruites{
	
	
	void m2() {
		super.m1();
		System.out.println("banana is a fruite");
		
	}
}

public class Inheritance {
	public static void main(String[] args) {
		//Fruites f=new Fruites();
		//f.m1();
		Banana b=new Banana();
		//b.m1();
		b.m2();
	}
	
	
}
