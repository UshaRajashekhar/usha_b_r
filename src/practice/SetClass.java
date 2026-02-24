package practice;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class SetClass {

	public static void main(String[] args) {

		HashSet obj=new HashSet();
		obj.add(10);
		obj.add("usha");
		obj.add(20);
		obj.add(null);
		obj.add("");
		obj.add(50);
		obj.add(40);

		System.out.println(obj);
		obj.remove("");
		System.out.println(obj);
		if(obj.contains("priya")) {
			System.out.println("has name usha");
		}else {
			System.out.println("not conatins");
			
		}
			obj.clear();//this method clear all the values from the set
			System.out.println(obj);


		
			System.out.println("***********STORING STRING VALUES***********************");
			//when we Store any one of particular type of data then we use <>this symbol for defining type of data
		HashSet<String> hs=new HashSet<>();
		hs.add("Earth");
		hs.add("water");
		hs.add("Air");
		hs.add("Fire");
		hs.add("Fire");//hashset not allows duplicate values

		System.out.println(hs);
		System.out.println("***********FETCHING VALUES USINF FOR EACH-LOOP***********************");
		for(String s:hs) {
			System.out.println(s);
		}
		System.out.println("---------------------------------");
		
		HashSet<Integer> hsInteger= new HashSet<>();
		hsInteger.add(30);
		hsInteger.add(10);
		hsInteger.add(30);
		hsInteger.add(20);
		hsInteger.add(30);
		
		
		System.out.println(hsInteger);
		
		
	}

}
