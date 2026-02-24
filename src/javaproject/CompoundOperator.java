package javaproject;

public class CompoundOperator {
	

	public static void main(String[] args) {
		int a=10;
		a+=5;//15
		int b=(a*=a);//225
		int c=20;
		int d=10;
		d+=c;//10+20=30
		a-=b;//15-225=
		System.out.println(a);
		System.out.println(d);//10+20=30;
		System.out.println(b);


		int u=90;
		System.out.println(u); //a=90
		
		u+=9; //u=u+9 ==> u=90+9;  u=99;
		
		System.out.println(u);//a==>99
		
		byte p=90;  // byte + byte or int =result int
		p+=9; // b=b+9 CTE reason byte+int(byte)= result is int. here byte is ther i.e It's Compile Time Error.
		int b1=p+9;
		
		System.out.println(b1);
		byte j=10;
		j+=20;
		System.out.println(j);
		int j1=j+10;
		System.out.println(j1);
		byte us=30;
		byte pr=70;
		byte sh=(byte)(us+pr);
		System.out.println(sh);

		
	
	

		


	}

}
