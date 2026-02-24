package com.usha.java.precticeprogram;

import java.util.ArrayList;
import java.util.List;

public class AvoidingStringsList {

	public static void main(String[] args) {

		String str="java spring jme java jme spring dbms java ";
		String sarr[]=str.split(" ");
		List<String> slist= new ArrayList<>();
		for(String sobj:sarr) {
			if(!slist.contains(sobj)){
				slist.add(sobj);
			}else {//adding duplicates
				slist.add(sobj);
			}
		}
		System.out.println(slist);
	}

}
