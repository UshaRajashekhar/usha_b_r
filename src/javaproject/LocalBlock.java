package javaproject;

public class LocalBlock {
	{
		System.out.println("IIB");
		System.out.println("IIB executes every time when new obj of class is created");


	}
 LocalBlock() {
	 
		System.out.println("constructo");

}
	public static void main(String[] args) {
		new LocalBlock();
		new LocalBlock();

		

		int a=20;
		System.out.println(a);
		{
			a=10;
			
			System.out.println(a);
		}
		
		
	}
	static
	{
		int s=200;
		System.out.println(s);
	}

}
