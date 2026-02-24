package com.spring.core;

public class ClassB {
	int bid;
	ClassC classc;
	public ClassB(int bid,  ClassC classc) {
		super();
		this.bid = bid;
		this.classc = classc;
	}
	public ClassB() {}
	public void printB() {
		System.out.println("b id "+bid);
		classc.printC();
	}
	
	
	

}
