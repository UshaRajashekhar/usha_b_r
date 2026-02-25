package com.may.java.core.oops;

class Test{
	int a, b; // instance variables
	
	String name;// instance variable  default value is null.
	
	static int c; // static datatType variable;
	// can be used initializing the instance variables.
	public Test(int a, int b, String name) {//Local variable
		this.a=a; // this- current object/instance object.
		this.b=b;
		this.name=name;
	
	}
	
	void print() {
		System.out.println("a value is : "+a+ " b value is : "+b);
		System.out.println("name is : "+ name);
	}
}

public class ContructorParameterEx {

	public static void main(String[] args) {
		Test t= new Test(10,20, "SNR");
		//obj.methodName();
		t.print();

	}

}
