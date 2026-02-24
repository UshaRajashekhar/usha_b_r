package oops;

public class RecursionClass {
	
	public  static int factorial(int a) {
		if(a<=1) {
			return 1;
			
		}else {
			return a*(factorial(a-1));
		}
	}

	public static void main(String[] args) {

		System.out.println(factorial(4));
		display();
		
	}
	
	
	static int b=0;
	public static void  display() {
		b++;
		if(b<=4) {
			System.out.println("hello world"+b);
			display();
			
		}
		
		for(;b<=5;) {
			System.out.println("hello world"+b);
			display();

		}
		
		while(b<=3) {
			System.out.println("hello world"+b);
			display();
		}
		
		
		
	}
	
	

}
