package javaproject;

public class StringConcatination {

	public static void main(String[] args) {
		int a=10;
		int b=2;
		String c=String.valueOf(a);//converting int to string
		
		System.out.println(a+"10");// int10 +string 10=1010;
		System.out.println((a+b)+"10");//(10+2)=12+10="1210";//String +integer =string;
		System.out.println("usha "+a+b);
		System.out.println(a+b+" usha");// 12+ usha=12usha;
		/* in string concatination it performs arithmetic operation when we place integer 
		value first , then it adds string value.if we place string first it will not perform any
		operations so o/p will be string only */ 
		System.out.println("usha "+(a*b));
		//System.out.println("result is "+a-b);//CTE
		System.out.println("result is "+(a-b));
		System.out.println(c);

		System.out.println(c+b);






	}

}
