package com.usha.core.opps.inheritence.association;

public class Aa  {
	
	Bb bb; // class can create  object but instance variable.  // Association - relation between the Objects
	//it is called  as Has a Relationship
	//Aa(){		}
	Aa(Bb bb){
		this.bb=bb;
	}
	
	public Bb getBb() {
		 return bb;
	}
	@Override
	public String toString() {
		return "Aa [bb=" + bb + "]";
	}
	
}
