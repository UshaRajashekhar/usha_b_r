package practice;

public class D2 {
	
	

	public static void main(String[] args) {
		int a=10;
		a+=20;
		System.out.println(a);
		int i=20;
		byte b=(byte)i;//type conversion
		int sum=b+i;
		System.out.println(sum);
		long l=1000L;
		int j=(int)l;
		System.out.println(j);
		//shift operator
		System.out.println(10>>3);//
		System.out.println(program(20));
		
		
		   
	}
	public static int program(int a) {
		System.out.println("hello");
		
		return a*a;
		

	}

}
