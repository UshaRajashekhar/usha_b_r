package com.usha.java.precticeprogram;
interface Milk{
	
		void m() ;
	}

interface Water{
		void w() ;
}
class Coffee  implements Milk,Water{
	

	@Override
	public void w() {
System.out.println("water is used for making coffee ");
	}

	@Override
	public void m() {
		System.out.println("milk is used for making coffee ");

	}
	void coffee() {
		System.out.println("both water and milk is needed to make coffee");
	}
}
public class Interface{
	public static void main(String[] args) {
		//Water w= null;
		//w=new Coffee();
		Coffee c= new Coffee();
		c.coffee();
		c.w();
		c.m();
	
		
		
	}


}
