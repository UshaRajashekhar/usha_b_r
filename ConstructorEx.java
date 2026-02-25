package com.may.java.core.oops;
class AAA{
	
 public	AAA(){
		
	}
}
public class ConstructorEx {
	
	
	//default constructor
	public ConstructorEx() {
		// TODO Auto-generated constructor stub
	}
	
	

	public static void main(String[] args) {
		
		// Classname obj= new ClassName();
		//ClassName obj= new Constructor();
		
		ConstructorEx obj= new ConstructorEx();
		
		System.out.println(obj); //com.may.java.core.oops.ConstructorEx@hashCode
		
		AAA aaa=new AAA();
		System.out.println(aaa);//com.may.java.core.oops.AAA@hashCode
		

	}

}
