package com.usha.core.comparable.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableCollegeClass {

	public static void main(String[] args) {
		//create object of the class and pass the parameter values
		CollegeClass clg1=new CollegeClass("Cit",25002,"Gubbi",1000);
		CollegeClass clg2=new CollegeClass("Sit",25001,"Tumkur",200);
		CollegeClass clg3=new CollegeClass("Rv",19052,"Banglore",100);
		CollegeClass clg4=new CollegeClass("BIT",10051,"Banglore",500);
		CollegeClass clg5=new CollegeClass("MIT",21362,"Manglore",2000);
		//create arraylist 
		List<CollegeClass>list=new ArrayList<>();
		//add object to list
		list.add(clg1);
		list.add(clg2);
		list.add(clg3);
		list.add(clg4);
		list.add(clg5);
		//use collection class for sort the  list
Collections.sort(list);
//for-each loop for fetching values
for(CollegeClass cc:list) {
	System.out.println("Collage name = "+cc.getClgname()+"pincode = "+cc.getPincode()+"College address = "+cc.getClgaddress()+"cutoff-list= "+cc.getCutofflist());
}
		
	}

}
