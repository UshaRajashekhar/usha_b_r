package practice;

public class Blocks {
	int a=12;
	String name="Akanksha";
	{
		int a=22;
		String name="usha";
		System.out.println(a+":"+name);
		
	}
	Blocks(){
		int a=20;
		String name="priya";
		System.out.println(a+":"+name);

	}
	static {
		int c=10;
		String fruite="Apple";
		System.out.println(c+"-"+fruite);
	}
	void display() {
		System.out.println(a+":"+name);

	}
	

	public static void main(String[] args) {
		new Blocks();//we can call blocks and constructor by using new and constructor() name
		Blocks blocks=new Blocks();//here we need to create reference object of the class to call method
		blocks.display();//and method does not execute values that are created inside blocks or constructor we need to initialize inside a class.
		{
			String color="Pink";
			System.out.println(color);
		}
		System.out.println("main method");


	}

}
