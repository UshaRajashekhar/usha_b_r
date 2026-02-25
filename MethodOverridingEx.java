package com.may.java.core.oops;


// Method overriding- def: writing one or more methods in super or sub class
// methodName is same, parameters/arguments are same, Return type is also same is called- Method overriding.

class SuperClass1{
	public int  calculate(int a) {
		System.out.println(" Super class is having calculate method...");
		return a+a;
	}
	
	public float  calculate(float a, float b) {
		System.out.println(" Super class is having calculate method...");
		return a-b;
	}
	
}

class SubClass1 extends SuperClass1{// IS - A relationship-- Inheritance
	@Override
	public int calculate(int a) {
		System.out.println(" SubClass class is having calculate method...");
		return a*a;
	}

	@Override
	public float calculate(float a, float b) {
		System.out.println("sub class of float...");
		return a/b;
	}
	
	

}


public class MethodOverridingEx {

	public static void main(String[] args) {
		
		// below code - Inheritance - code reusability  
		// ClassName obj= new className();
		SubClass1 subObj= new SubClass1();
		
		//objectName.methodname();
		int result=0;
		 result=subObj.calculate(2);
		System.out.println("result : "+result);
		
		float f=0.0f;
		 f=subObj.calculate(8, 2);
		System.out.println("float value is = "+f);
		
		//Polymorphism -code flixibility
		SuperClass1 supobj=null;
		
		supobj= new SubClass1();
		
		 result=supobj.calculate(3);
		System.out.println("result : "+result);
		
		 f=supobj.calculate(16, 2);
		System.out.println("float value is = "+f);//8
	
	}

}
