package javaproject;

public class TernaryOperator {

	public static void main(String[] args) {

		int a=10;
		int b=20;
		int c=a>b?a:b;
		System.out.println(c);
		
		int a1=1;
		int a2=2;
		int j=(++a1==++a2)?a1:a2;//here a is 2 and b is 3 
		System.out.println(j);
		System.out.println(a1);
		System.out.println(a2);
		boolean b1=true;
		boolean c1=false;
		boolean d1=(true==true)?true:false;
		boolean d2=(true==false)?true:false;

		System.out.println(d1);
		System.out.println(d2);

		



		

		
	}

}
