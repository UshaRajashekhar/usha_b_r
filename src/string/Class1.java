package string;

import java.util.Arrays;

public class Class1 {

	public static void main(String[] args) {

		// converting string to char array[];
		String str = "usha rajashekhar baraguru";
		char ch[] = str.toCharArray();
		System.out.println(Arrays.toString(ch));
		for (char s : ch) {
			 System.out.println(s);
		}

		//
		String s[] = str.split("//+s");
		System.out.println(Arrays.toString(s));

		for (String ss : s) {
			System.out.println(s);
			System.out.println(ss.toUpperCase());
			System.out.println(Arrays.toString(s));

		}
		// using string buffer
		StringBuffer sb = new StringBuffer();
		for (String s1 : s) {
			sb.append(s1);
			// System.out.println(sb.toString().toLowerCase());
			
			String string="my name is usha";
			String str1[]=string.split(" ");
			for(String so:str1) {
				System.out.println(so);
			}
			

		}
		

	}

}
