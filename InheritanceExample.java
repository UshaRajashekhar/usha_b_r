package com.may.java.core.oops;


 class SuperClass{
	int a;
	
	public void show() {
		System.out.println("=====SuperClass class has show()====="+a);
	}
}
 
 class SubClass extends SuperClass{
	 
	 int b;
	 
	 public void display() {
		 System.out.println("=======Sub class has display()====="+b);
	 }
	 
 }

public class InheritanceExample {

	public static void main(String[] args) {
   
		SubClass obj= new SubClass();
		obj.a=10;
		obj.show(); // code reusability
		obj.b=20;
		obj.display();

	}

}
