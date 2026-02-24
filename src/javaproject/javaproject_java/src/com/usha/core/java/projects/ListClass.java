package com.usha.core.java.projects;

import java.util.ArrayList;
import java.util.List;

public class ListClass {

	public static void main(String[] args) {
 
		String str="apple banana apple apple orange";
		String s[]=str.split(" ");
		List<String> list=new ArrayList<>();
		for(String sobj:s) {
			if(list.contains(sobj)) {
				list.add(sobj);
			}/*else {
				list.add(sobj);
			}
			*/
		}
		System.out.println(list);
	}

}
