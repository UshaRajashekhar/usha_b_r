package com.usha.core.comparable.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparaterClass {
	public static void main(String[] args) {
		Show sobj1=new Show("dkd",1,"usha");
		Show sobj2=new Show("sa,re,ga,ma,pa",5,"priya");
		Show sobj3=new Show("idol",10,"lasya");
		Show sobj4=new Show("bb",1,"spandana");
		List<Show>list=new ArrayList<>();
		list.add(sobj1);
		list.add(sobj2);
		list.add(sobj3);
		list.add(sobj4);
		Collections.sort(list,  new ShowSNameComparator()); //new MyClass());
		for(Show sh:list) {
			System.out.println("Show name = "+sh.getSname()+"\t"+" c- id= "+sh.getCid()+"\t"+" Contestent name= "+sh.getCname());
		}

	}
	

}
