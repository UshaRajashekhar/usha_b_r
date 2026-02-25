package com.may.java.core.oops;


class Shape{

	public void area() {
		System.out.println("Shape");
		
	}
	
}

class Rectangle extends Shape{
	
	public void area() {
		System.out.println("area of reactagle...");
	}
	
}

class Square extends Shape{
	
	public void area() {
		System.out.println("Square");
	}
	
}


public class PloymorphismEx {

	public static void main(String[] args) {
		Shape s=null;
		s= new Rectangle();
		s.area();
		
		s= new Square();
		s.area(); // Adv : code flixibility
		
		// here Shape object is containg Rectangle object and Square object.
		// def: one object having different forms(Reactangle, square)
		//Rectangle s1= new Shape();// super class can not create object and can't assign to subclass object.
		

	}

}
