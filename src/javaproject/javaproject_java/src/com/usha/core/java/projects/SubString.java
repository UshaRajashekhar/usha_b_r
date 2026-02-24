package com.usha.core.java.projects;

public class SubString {

	public static void main(String[] args) {

		String str="java Program";
		String s="java";
		
		//boolean value=str.contains(s);
		if(str.contains(s)) {
			System.out.println(str+"  contains  "+s);

		}else {
			System.out.println(str+" not conatins "+s);
		}
	}

}


