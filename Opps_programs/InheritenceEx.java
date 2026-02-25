package com.may.java.core.oops;


class Animal{
  String aname; 
 void eat() {
	 System.out.println("Animal is eating..."+aname);
 }
 
}

class Dog extends Animal{
	
	String name;
	
	void bark() {
		System.out.println(" Dog is barking..."+name);
	}
	
}

class Cat extends Animal{
	
	String name;
	
	void meow() {
		System.out.println(" Cat is meow..."+name);
	}
	
	/*String aname; 
	 void eat() {
		 System.out.println("Animal is eating..."+aname);
	 }*/
	 
	
}




public class InheritenceEx {

	public static void main(String[] args) {
		// adv - code reusability 
		
		Dog d= new Dog();
		d.name="Hasky";		
		d.aname="Dog";
		d.eat();// inheritence - super class contains 
		//all properties and method inherited or derived to the sub class automatically. 
		
		d.bark();
		
		System.out.println("===============");
		
		Cat c= new Cat();
		
		c.aname="Cat";
		c.name="Lily";
		
		c.eat();
		c.meow();

	}

}
