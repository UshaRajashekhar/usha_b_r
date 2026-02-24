package com.usha.javaeightfeatures;
interface MyInterface{
		void show();
		default void display() {
			System.out.println("default  method");
			
		}
		static void method(int a) {
			System.out.println("static method"+(a+a));
		}
}
public class FunctionInterface {

	public static void main(String[] args) {
 
		MyInterface mf=()->{
			System.out.println("Java 8 features \'functional interface\'");
		};
			mf.show();
			mf.display();
			MyInterface.method(10);
			
			
		}
	
	}


