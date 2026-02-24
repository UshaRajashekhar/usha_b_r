package com.usha.java.precticeprogram;

public class StringReverseUsingStringBuilder {

	public static void main(String[] args) {

		String s="string is a sequence of character enclosed within douple quote";
		String str[]=s.split(s);
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<str.length;i++) {
			String words = str[i];
			StringBuilder reverse =new StringBuilder();
			for(int j=words.length()-1;j>=0;j--) {
				reverse.append(words.charAt(j));
				
			}
			sb.append(reverse);
			if(i<s.length()-1) {
				sb.append(" ");
			}
		}
		System.out.println(sb.toString());
	}

}
