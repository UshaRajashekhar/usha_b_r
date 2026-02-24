package com.java.spring.singletonpattern;

public class SingletonTestClass {

	public static void main(String[] args) {
	SingleTonPatternEx spe=SingleTonPatternEx.getMethod();
	System.out.println(spe.hashCode());
	

	}

}
