package oops;

public class Throws {

	public static void method() {

		
		try {
			int a=10;
			int result= a/0;
			if(a==0) {
				System.out.println("a is zero");
			}
			
		}catch(ArithmeticException ae) {
			System.out.println("Arithmetic Exception");
			
		}
		
		
		
		
	}
	public static void main(String[] args) throws Exception  {
		
		method();

	
	}

}
