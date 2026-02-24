package com.usha.exception;

import java.util.StringTokenizer;

public class CharacterTokenEx {

	public static void main(String[] args) {
		String str="springboot";
		
		
		for(int i=0; i<str.length();i++) {
		/*	if(str.charAt(i)=='a') {
				System.out.print(str.charAt(i));
			}else {*/
			System.out.print(str.charAt(i));
			//}
			
			if(i<str.length()-1) {
				System.out.print(",");
			}
		}

	}

}
