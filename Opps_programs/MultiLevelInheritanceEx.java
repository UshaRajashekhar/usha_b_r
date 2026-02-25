package com.may.java.core.oops;

// Multi-level -Inheritance Example
class AnimalOne{
	 int a;
	void eat() {
		System.out.println("eating....");
	}
}

class DogOne extends AnimalOne{
	int b;
	void bark() {
		System.out.println("barking....");
	}
}


class BobyDog extends DogOne{
	int c;
	void weep() {
		System.out.println("weeping....");
	}
}



public class MultiLevelInheritanceEx  {

	public static void main(String[] args) {
		
		BobyDog bd=new BobyDog();//ClassName object= new Classname();
		bd.eat(); // object.methodName();  How to call instance Method?
		bd.bark();
		bd.weep();
		bd.a=10;  //syntax: object.variableName=value;
		bd.b=20;
		bd.c=30;
		System.out.println("A value is "+ bd.a);
		System.out.println("B value is "+ bd.b);
		System.out.println("C value is "+ bd.c);
		
		

	}

}
