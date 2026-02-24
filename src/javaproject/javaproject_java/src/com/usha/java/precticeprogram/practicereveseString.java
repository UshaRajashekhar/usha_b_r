package com.usha.java.precticeprogram;

public class practicereveseString {
	public static void main(String[] args) {
		String word="java python sql list ";
		StringBuffer sb=new StringBuffer();
		sb.append(word);
		System.out.println(sb.reverse().toString());//here this function reverse whole sentence 
		System.out.println("reversing string words in the same place  ");
		String sarr[]=word.split(" ");
		StringBuffer originalstring =new StringBuffer();
		for(int i=0;i<sarr.length;i++ ) {
			String arrofwords=sarr[i];
			StringBuffer reversestring=new StringBuffer();
			for(int j=arrofwords.length()-1;j>=0;j--) {
				reversestring.append(arrofwords.charAt(j));
			}
			originalstring.append(reversestring);
			if(i<sarr.length-1) {
				originalstring.append(" ");
			}
		}
		System.out.println(originalstring.toString());
		
	}

}
