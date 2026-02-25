package com.may.java.core.oops;


class Vehicle{
	void run() {
		System.out.println("Vehicle is running....");
	}
}

//creating sub class/child class
class Bike  extends Vehicle{
	
	// defining here the same method as parent class
	void run() {
		System.out.println("Bike is running safely.");
	}
	
}
public class MethodOverrideTest {

	public static void main(String[] args) {
		// Inheritance : code reusability - don't create super class object,
		// create sub class object, obj.methodName() derived to the sub class automatically.
		
		Bike bike= new Bike();
		
		bike.run();
		
		
		
		
		/*Vehicle v= new Vehicle();
		v.run();
		*/
		
		

	}

}
