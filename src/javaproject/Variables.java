package javaproject;

public class Variables {
	int age;// instance variables
	String name;
	double salary = 100000.00;
	static int i;// static variables declared inside the class and method with static keyword

	public void display() {
		String Place = "baraguru";// local variables inside method
		System.out.println(name);
		System.out.println(salary);

		System.out.println(Place);

	}

	public static void show() {
		System.out.println(i);
	}

	public static void main(String[] args) {
		Variables obj = new Variables();
		obj.age = 20;
		obj.name = "usha";
		obj.display();
		Variables.show();

	}

}
