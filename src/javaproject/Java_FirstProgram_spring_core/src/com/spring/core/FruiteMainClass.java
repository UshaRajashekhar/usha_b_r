package com.spring.core;


public class FruiteMainClass {
	
	ClassFruite cf;
	FruiteMainClass(ClassFruite cf){
		this.cf=cf;
		
	}
	public void getMain() {
		System.out.println("mainClass");
		cf.getFruite();
	}
}
