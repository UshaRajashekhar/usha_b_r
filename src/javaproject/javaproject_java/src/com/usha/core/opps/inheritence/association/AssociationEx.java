package com.usha.core.opps.inheritence.association;


public class AssociationEx {

	public static void main(String[] args) {
		
		Aa aa= new Aa( new Bb(10));
		System.out.println(aa.getBb().getA());
		
	
		

	}

}
