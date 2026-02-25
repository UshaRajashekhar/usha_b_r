package com.may.java.core.oops;


class RBI{
	
	int getRateOfinterst() {
		return 0;
	}
}


class SBI extends RBI{
	
	int getRateOfinterst() {
		return 8;
	}
	
}

class HDFC extends RBI{
	
	int getRateOfinterst() {
		return 7;
	}
	
}


class ICICI extends RBI{
	
	int getRateOfinterst() {
		return 9;
	}
	
}
public class RealTImeExMethodOverriding {

	public static void main(String[] args) {
		// Inheritance..
		SBI s=new SBI();
		System.out.println("SBI rate Of interst is :: "+s.getRateOfinterst()); // string + integer=String
		
		HDFC h=new HDFC();
		System.out.println("HDFC rate Of interst is :: "+h.getRateOfinterst());
		
		ICICI i= new ICICI();
		System.out.println("ICICI rate Of interst is :: "+i.getRateOfinterst());
		
		System.out.println("===================");
	
		// Polymorphism -ex
		RBI rbi= null;
		// SBI s1=new SBI();
		rbi=new SBI();;
		//int result=rbi.getRateOfinterst();
		
	  System.out.println("SBI rate Of interst is ::"+rbi.getRateOfinterst());
		 rbi = new HDFC();
		 
		 System.out.println("HDFC rate Of interst is ::"+rbi.getRateOfinterst());
		 
		 rbi= new ICICI();

		 System.out.println("ICICI rate Of interst is ::"+rbi.getRateOfinterst());
	}

}
