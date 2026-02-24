package com.usha.java.precticeprogram;

public class PremutationClass {

	public static void permute(String str,String prefix) {
		if(str.isEmpty()) {
			System.out.println(prefix);
		}else {
			for(int i=0;i<str.length();i++) {
				String result= str.substring(0, i)+str.substring(i+1);
				permute(result, prefix+str.charAt(i));
			}
		}
	}
	public static void main(String[] args) {
		permute("abc", " ");
		
		
	}

}
