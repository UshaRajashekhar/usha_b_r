package com.usha.exception;

public class UserdefineExceptionClass {
	public static void display(int age) throws Ownexception {
		if(age>=18) {
			System.out.println("He/She is eligiable for vote");
		}else {
			throw new Ownexception("age is not greatter than 18, your age is "+age );
			
		}
	}

	
	public static void main(String[] args) throws Ownexception {
		display(9);
		
		
	}

}
