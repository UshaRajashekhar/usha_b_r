package oops;

public class MethodOverRiding {
	String name;
	int age;
	String place;
	void show(String name,int age) {
		System.out.println("name and age ::" +age);
	}
	void show(String name,int age,String place) {
		System.out.println("name "+ name +"age " + age+ "and place "+ place);
	}

	public static void main(String[] args) {
		MethodOverRiding obj=new MethodOverRiding();
		obj.show("usha", 23);
		obj.show("Usha", 23, "baraguru");
		 
		
	}

}
