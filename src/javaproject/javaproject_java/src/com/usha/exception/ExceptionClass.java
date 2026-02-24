package com.usha.exception;

public class ExceptionClass {

	public static void main(String[] args) {
int a=10;
int b=0;
		try {
			int c=a/b;
		}catch(ArithmeticException ae) {
			//ae.printStackTrace();

		}
	
			int e=20;
			if(e<=18) {
				throw new ArithmeticException("not eligible for vote");
			}else {
				System.out.println("eligible");
			}
		
		
	}

}
