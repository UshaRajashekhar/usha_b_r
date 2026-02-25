package com.may.java.core.oops;

class Person{
	String color="white";
	
	void displayColor() {
		System.out.println("Person color::"+ color);//white
	}
}

class AnotherPerson extends Person{
	
	String color;//="black";
	
	
	public AnotherPerson(String value) {
		// TODO Auto-generated constructor stub
		color=value;
	}
	
	
	 void printColor() {
		System.out.println(" Another Person color::"+color);//black
		//System.out.println("Person color::"+ super.color);//white
        super.displayColor();
	}
	
}

public class SuperEx {

	public static void main(String[] args) {
		 AnotherPerson ap=new AnotherPerson("Black");
		 ap.printColor();

	}

}
