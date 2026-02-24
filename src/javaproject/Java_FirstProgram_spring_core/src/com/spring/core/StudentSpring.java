package com.spring.core;

public class StudentSpring {
	int regno;
	String name;
	String address;

	/*
	 * public StudentSpring(int regno, String name, String address) { super();
	 * this.regno = regno; this.name = name; this.address = address; }
	 */
	
	public int getRegno() {
		return regno;
	}
	public void setRegno(int regno) {
		this.regno = regno;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getName() {
		return name;
	}
	public String getAddress() {
		return address;
	}
	@Override
	public String toString() {
		return "[regno=" + regno + ", name=" + name + ", address=" + address + "]";
	}

}
