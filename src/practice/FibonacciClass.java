package practice;

public class FibonacciClass {

	public static void main(String[] args) {
		int n=10;
		int f1=0;
		int f2=1;
		for(int i=0;i<n;i++) {
		int f3=f1+f2;
		System.out.println(f3);
		//swap here
		f1=f2;
		f2=f3;
		
		
		}
		
	}

}
