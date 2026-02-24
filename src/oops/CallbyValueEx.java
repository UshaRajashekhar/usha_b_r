package oops;

public class CallbyValueEx {
	
	void calculate(int a,int b) {
		int result =a*b;
		a=result+b;
		System.out.println(result);
		System.out.println(a);

		
	}

	public static void main(String[] args) {

		int num =20;
		CallbyValueEx obj=new CallbyValueEx();
		obj.calculate(10, num);
		System.out.println(num);

		
	}

}
