package javaproject;

public class practice {
	String name;
	String place;
	int age;
	static String fathername;
	static String mothername;

	public void display() {
		System.out.println("hi " + name);
		System.out.println("you are  " + age);
		System.out.println("you are  from " + place);
	}

	public static void parent() {
		System.out.println("your Father Name is  " + fathername);
		System.out.println("your Mother Name is  " + mothername);
	}

	public static void main(String[] args) {
		practice obj = new practice();
		obj.name = "Usha";
		obj.place = "Baraguru";
		obj.age = 22;
		practice.fathername = "Rajashekhar";
		practice.mothername = "Shyamala";
		obj.display();
		practice.parent();
	}

}
