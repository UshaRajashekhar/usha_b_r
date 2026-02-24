package com.usha.core.comparable.test;

public class CollegeClass implements Comparable<CollegeClass>{//create a class that implements comparable method
String clgname;//declare variables
int pincode;
String clgaddress;
int cutofflist;
public CollegeClass(String clgname,int pincode,String clgaddress,int cutofflist) {//create constructor
	this.clgname=clgname;//assign local value to the instance value 
	this.pincode= pincode;
	this.clgaddress=clgaddress;
	this.cutofflist=cutofflist;
	
	
}
	//add getter methods
	public String getClgname() {
	return clgname;
}

public int getPincode() {
	return pincode;
}

public String getClgaddress() {
	return clgaddress;
}

public int getCutofflist() {
	return cutofflist;
}

	@Override
	public int compareTo(CollegeClass c) {//add integer based condition  
		/*if(this.cutofflist==c.getCutofflist()) {
		return 0;
		}else if(this.cutofflist>c.getCutofflist()) {
			return 1;
		}else {
			return -1;
		}
		*/
		return this.clgname.compareTo(getClgname());
	}
	

}
