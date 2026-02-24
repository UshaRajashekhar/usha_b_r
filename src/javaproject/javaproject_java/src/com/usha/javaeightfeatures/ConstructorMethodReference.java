package com.usha.javaeightfeatures;
interface ConstructorMethod{
	void m();
}
public class ConstructorMethodReference {
	public ConstructorMethodReference() {
		System.out.println("constructor method reference");
	}
	 void show() {
		System.out.println("method in constructor intereface reference");
	}

	public static void main(String[] args) {
		ConstructorMethod cm=ConstructorMethodReference::new;
		cm.m();
		ConstructorMethodReference obj= new ConstructorMethodReference();
		cm=obj::show;
		
		cm.m();
		

	}

}
