package com.usha.core.java.innerclass;
class OutterOne{
	public static class Inner{
		String name;
		int age;
		void display(String name,int age) {
			
			System.out.println("name : "+name+"\n  age : "+age);
		}
	}
}
public class StaticInnerClass {
	public static void main(String[] args) {
		OutterOne.Inner inner=new OutterOne. Inner();
		inner.display("usha", 22);

		
	}

}
