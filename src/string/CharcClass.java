package string;

import java.util.Scanner;

public class CharcClass {

	public static void main(String[] args) {

		//Character ch;
		Scanner sc=new Scanner(System.in);
		/*System.out.println("enter a charcater ");

		char c=sc.next().charAt(0);
		System.out.println("Entered character:: "+c +" is "+Character.isLetterOrDigit(c));
		
		*/
		Character chh;
		System.out.println("enter any character ");
		char c1=sc.next().charAt(0);
		if(Character.isLetter(c1)) {
			System.out.println("true");

		}else {
			System.out.println("false");
		}
		
		
	}

}
