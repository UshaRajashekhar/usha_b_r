package oops;


 class OppsInheritance extends Animal {
	

	public static void main(String[] args) {
		OppsInheritance oppsInheritance=new OppsInheritance();
		
		oppsInheritance.eat();
		oppsInheritance.sound();
		System.out.println("====================");
		Cat cat=new Cat();
		cat.eat();
		cat.name="cat";
		cat.sound();
		cat.name(cat.name);
		
		Dog dog =new Dog();
		dog.eat();
		dog.name="tomy";
		dog.sound();
		dog.name1(dog.name);
	}

}
class Animal{
	
	void eat() {
		System.out.println("drinks milk");
	
			
		}
	void sound() {
		System.out.println("make sound its hears like ::");
	}
}
class Cat extends Animal{
	String name="Whity";
	void name(String name) {
		System.out.println(name+"name is whity");

	}

}
class Dog extends Animal{
	String name="Tomy";
	void name1(String name) {
		System.out.println(name+"name is tomy");

	}
}
