package com.usha.javaeightfeatures;
interface SuperMethod{
	void display();
}
class Animale{
	String name;
	void eat(String name){
		System.out.println(name+"eat carrot");
		
	}
}
class cat extends Animale{
	void sound() {
		System.out.println("cat make sounds");
		

	}
	void show() {
		
	}
	
}
public class SuperMethodReference {
	public static void main(String[] args) {
	}

}
