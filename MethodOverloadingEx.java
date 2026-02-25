package com.may.java.core.oops;




class Overloading{

public int calculate(int a){
//System.out.println("Multiplication of the value = "+(a*a));
 return a*a;
}

public int calculate(int a, int b){
//System.out.println("Addition of the value = "+(a+b));
return a+b;//optional
}

public float calculate(float a, float b){
//System.out.println("Division of the value = "+(a/b));
return a/b;

}

}//class



public class MethodOverloadingEx {

	public static void main(String[] args) {
		Overloading obj= new Overloading();
		
		//int resultMultiplication=obj.calculate(2);//4   
		System.out.println("Multiplication of the value = "+obj.calculate(2));
		//int resultAddition=obj.calculate(4, 6);//10
		System.out.println("Addition of the value = "+obj.calculate(4, 6));
		//float resultDivision=obj.calculate(4.0f, 2.0f);//2.0f
		System.out.println("Division of the value = "+obj.calculate(4.0f, 2.0f));
	}

}
