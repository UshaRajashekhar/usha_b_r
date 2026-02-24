package com.usha.javaeightfeatures;
interface Staticmethod{
	void show();
}

public class StaticMethodReference {
	public static void display() {
		System.out.println("static method interface reference");
	}

	public static void main(String[] args) {
		
		Staticmethod sm=StaticMethodReference::display;
		sm.show();
	}

}

