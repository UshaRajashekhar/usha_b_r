package com.usha.core.java.projects;

public class StringVowelsAndConstantsTest {

	public static void main(String[] args) {
		
		String str="Shamalamma";
		str=str.toLowerCase();
	   
		
		int countVowles=0;
		int countConstantss=0;
		for(char c:str.toCharArray()) {
			if("aeiou".contains(c+"")) {
				countVowles++;
			}else {
				countConstantss++;
			}
		}
		
		System.out.println("the given String  count of vowles ::"+countVowles);
		System.out.println("the given String  count of Constatns ::"+countConstantss);
		
		
		System.out.println();
		System.out.println("===========given String , each subString count vowels and constants.=======================");
		String str1="Nagaraju Sriranga";
		 String sArr[]=str1.split(" ");
		printAnArray(sArr);
		

	}

	private static void printAnArray(String[] sArr) {
		for(String s:sArr) {
			int countVowles=0;
			int countConstantss=0;
			for(char c:s.toCharArray()) {
				if("aeiou".contains(c+"")) {
					countVowles++;
				}else {
				countConstantss++;
				}
					
			}
			
			System.out.println("The given  sub String is vowels count :: "+s+"="+countVowles);
			System.out.println("The given  sub String is countConstantss count :: "+s+"="+countConstantss);
		}
		
	}

}
