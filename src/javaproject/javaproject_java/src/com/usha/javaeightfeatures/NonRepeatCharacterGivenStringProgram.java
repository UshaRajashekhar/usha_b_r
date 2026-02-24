package com.usha.javaeightfeatures;

public class NonRepeatCharacterGivenStringProgram {

	public static void main(String[] args) {
		
		String str="javaprogram";
		
		char[] chArr=str.toCharArray();
		
		StringBuffer sb= new StringBuffer();
		
		for(char c:chArr) {
			if(str.lastIndexOf(c) == str.indexOf(c)) {
			System.out.println("non-repeat character ::"+c);
			sb.append(c);
			}
			
		}
    
		System.out.println("non-repeat character ::"+sb.toString());
	}

}
