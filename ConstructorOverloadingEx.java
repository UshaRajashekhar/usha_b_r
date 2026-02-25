package com.may.java.core.oops;


class Calculate{
	// Usefully in project....

	public Calculate(){
		System.out.println("==========default Constractor==========");
	}
	
	public Calculate(int a){
		System.out.println("addition = "+(a+a));
		
	}
	
	public Calculate(int a, int b){
		System.out.println("Multiplication = "+(a*b));
	}
	public Calculate(float a, float b){
		System.out.println("Division = "+(a/b));//16.0/4.0= 4.0	
	}
	
}

public class ConstructorOverloadingEx {

	public static void main(String[] args) {
		//How to create object? 
		//Syntax: ClassName obj= new ClassName();
		Calculate c=null;
		 c=new Calculate();// when we can create obj with new operator along with default Constructor.
		 c=new Calculate(4);
		c= new Calculate(3,4);
		c= new Calculate(16.0f,4.0f);  //4/16=0.25
	}

}
