package com.java.spring.singletonpattern;

public class SingleTonPatternEx {
	private static SingleTonPatternEx sc=new SingleTonPatternEx();
	private SingleTonPatternEx() {
			
		}
	public static SingleTonPatternEx getMethod() {
		System.out.println("singleton design pattern");
		return  sc;

	}

}
