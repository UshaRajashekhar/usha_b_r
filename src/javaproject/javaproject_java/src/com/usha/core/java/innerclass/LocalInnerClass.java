package com.usha.core.java.innerclass;
class LocalOutter{
	
	void show() {
		System.out.println("Local Outter Class  ");
		class LocalInner{
			void display() {
				System.out.println("Local Inner Class inside a method");
				
			}
		}
		LocalInner localinner=new LocalInner();
		localinner.display();
	}
}
public class LocalInnerClass {

	public static void main(String[] args) {
		LocalOutter localoutter=new LocalOutter();
		localoutter.show();
	}

}
