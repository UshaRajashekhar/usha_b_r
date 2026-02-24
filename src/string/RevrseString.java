package string;

import java.util.Arrays;

public class RevrseString {

	public static void main(String[] args) {
		String strReversePosition = "I am Srirnga Nagaraju";
		strReversePosition = strReversePosition.toLowerCase();
		StringBuffer sb = new StringBuffer();
		String wordArr[] = strReversePosition.split("//s");
		for (String str : wordArr) {
			sb.append(str).reverse();
		}
		System.out.println("Reverse word given position ::" + sb.toString());

		System.out.println("======================");
		String s = "times of india";
		s = s.toUpperCase();
		StringBuffer sb1 = new StringBuffer(s).reverse();
		System.out.println(sb1.toString());
		
		
		System.out.println("======================");
	    String str[]=	s.split(" ");
	    //System.out.println(Arrays.toString(str));
	    String reverse=" ";
		for(String word:str) {
		for(int i=word.length()-1; i>=0;i--) {
			reverse+=word.charAt(i);
			
			//System.out.println(word);
		}
		}
		
		System.out.println(reverse);

	}

}
