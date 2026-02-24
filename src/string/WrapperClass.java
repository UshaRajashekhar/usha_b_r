package string;

import java.util.Scanner;

public class WrapperClass {

	
	public static void main(String[] args) throws Exception {
		int a=10;
		Integer b=a;
		//System.out.println(Integer.parseInt("usha"));
		System.out.println(b);

		
		System.out.println("===========charcater class===========");
		char c='5';//		char c=1, char c='10';-- > cte char should be single letter or single digit and inside single quote
		Character ch=c;
		System.out.println(Character.isDigit(ch));
		System.out.println(Character.isLetter(ch));
		System.out.println(Character.isLetterOrDigit(ch));
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a character:: ");
		//char d=sc.next().charAt(0);
		char c1=sc.nextLine().charAt(0);
		//System.out.println("enterd character is:"+ Character.isDigit(d));
		System.out.println("charcater  "+Character.isLetter(c1));
		
		
		



		
		
		
	}

}
