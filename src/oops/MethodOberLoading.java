package oops;

public class MethodOberLoading {
	int a;
	int b;
	float c;
	float d;
	int sum(int a,int b) {
		System.out.println("sum is ::"+(a+b));
		return a+b;
	}
	float Multiply(float c,float d) {
		System.out.println("multiplication is::"+(c*d));
		return c*d;
		
	}

	public static void main(String[] args) {
		MethodOberLoading obj=new MethodOberLoading();
		obj.sum(10, 50);
		obj.Multiply(25.2f, 52.21f);

	}

}
