package javaproject;

public class methods {
	String name;
	int age;
	public void show() {//default methods 
		
		System.out.println("hi "+name+" you are "+age);
	}
	public void display(String n,int a) {//method parameter
		name=n;
		age=a;
		System.out.println("hello "+name+" your age is "+age);
	}

	public static void main(String[] args) {
		methods obj=new methods();
		obj.name="usha";
		obj.age=22;
		obj.show();
		obj.display("usha",22);
	
	

	}

}
