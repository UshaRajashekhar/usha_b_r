package com.usha.core.opps.inheritence.association;

public class Student {

	String sname;
	int rgnum;
	public Student(String sname, int rgnum) {
		super();
		this.sname = sname;
		this.rgnum = rgnum;
	}
	public String getSname() {
		return sname;
	}
	public int getRgnum() {
		return rgnum;
	}
	@Override
	public String toString() {
		return "Student [sname=" + sname + ", rgnum=" + rgnum + "]";
	}
	
}
