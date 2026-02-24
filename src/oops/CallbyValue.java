package oops;

public class CallbyValue {
	int data;
	
		
		
	
	void display(int n) {
		n=n*10;
		System.out.println(n);
		
	}
	void show(int num) {
		num=num*2;
		System.out.println(num);
	}
	
	

	public static void main(String[] args) {
		int a = 10;
		int b;
		System.out.println(a);
		b=a;
		System.out.println(b);
		b=25;
		System.out.println(b);
		int number=50;
		CallbyValue obj=new CallbyValue();
		
		System.out.println(number);
		obj.display(number);
		System.out.println(number);
		
		System.out.println("====================");
		
		int num=100;
		System.out.println( num);
		obj.show(num);
		
		System.out.println("===============");
		System.out.println(num);


		
	


		
		
		
		
		

	}
	}

	




