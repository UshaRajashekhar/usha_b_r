package com.may.java.core.oops;


class Tea{	
	void makingTea() {
		System.out.println("Making Tea...");
	}
}

class Water extends Tea{
	void waterMethod() {
		System.out.println("adding water...");
	}
}

class Milk extends Tea{
	void milkMethod() {
		System.out.println("adding milk...");
	}
}

class Sugar extends Tea{
	void sugarMethod() {
		System.out.println("adding sugar...");
	}
}

public class HierarchalTestEx {

	public static void main(String[] args) {
		Sugar s= new Sugar();
		s.sugarMethod();
		s.makingTea();
		//s.milkMethod(); //CTE
		//s.waterMethod();//CTE

	}

}
