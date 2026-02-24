package javaproject;

public class LocalVariable {
	int a;
	static String str="usha";
	{
		//int b;//local variable must be initialize
		//System.out.println(b);//cte
	}
	{
		int c=10;
		System.out.println("Local variable "+c);
	}
	{
		//System.out.println("Local variable "+c);//same variable can not print in another block ,need to declare and initialize this block also
			//here initializing value to the same variable again
		int c=10;
		System.out.println("Local variable "+c);

	
	}
	static {
		//static int s=10;//no need declare static keyword inside static block
		int k=50;
		//System.out.println(s);
		System.out.println("Static variable "+k);
		System.out.println("Static variable "+str);

		
	}
	
	

	public static void main(String[] args) {

		new LocalVariable();
	}

}
