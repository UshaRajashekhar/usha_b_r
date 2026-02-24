package com.usha.core.java.projects;

public class StringVowels {
	public static void main(String[] args) {
		String str="java is a programming language";
		String s[]=str.split(" ");
		char ch[]=str.toCharArray();
		int count=0;
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if((c=='a')||(c=='e')||(c=='i')||(c=='o')||(c=='u')) {
				System.out.println(c);
				count++;
				
			}
		}
		System.out.println("given String ::"+str+"="+count);

	}

}//array consists of integer and special character some only integer
