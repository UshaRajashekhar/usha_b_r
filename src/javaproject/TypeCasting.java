package javaproject;

public class TypeCasting {

	public static void main(String[] args) {
		byte b=10;
		byte b1=20;
		int i=b+b1;
		System.out.println(i);
		int a=100;
		//byte c=a;//CTE can't convert int to byte;
		byte c1=(byte)a;// converting integer to byte;
		System.out.println(c1);

		float l=200.30f;
		//int i2=l;
		short j=(short)l;
		System.out.println(j);
		
		double d=220.20;
		float f=(float)d;
		System.out.println(f);

	}
	

}
