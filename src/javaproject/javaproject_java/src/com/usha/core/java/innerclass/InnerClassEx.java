package com.usha.core.java.innerclass;
class Outter{
	String name;
	class Inner{
		void show() {
			System.out.println("name is "+name);
		}
	}
}

public class InnerClassEx {

	public static void main(String[] args) {
		Outter outter=new Outter();
		Outter.Inner inner= outter.new Inner();
		outter.name="usha";
		inner.show();
	}

}
