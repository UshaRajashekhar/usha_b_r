package oops;

public abstract class SumClass {
	abstract void addition();

	void sum() {
		int a=10;
		int b=20;
		int sum=a+b;
		System.out.println(sum);

	}

	public static void main(String[] args) {

		//SumClass sumclass=new SumClass();//invalid
		System.out.println("sum class");
		SumClass sumclass;
		sumclass=new Multiply();
		
		sumclass.sum();
		System.out.println("multiply class");

		Multiply multiply=new Multiply();
		multiply.addition();
		multiply.sum();
	}

}
class Multiply extends SumClass{

	@Override
	void addition() {
		int a=20;
		int b=5;
		int result =a*b;
		System.out.println(result);
	}
	
}


