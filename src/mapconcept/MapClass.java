package mapconcept;

import java.util.Collection;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

public class MapClass {
	
	public static void main(String[]args) {
		Map<String,Integer>map=new Hashtable();//here map object can be anything i.e if both are same or different
		map.put("day", 1);
		map.put("Month", 30);
		map.put("year", 2025);
		System.out.println(map);
		System.out.println("==============KEY AND VALUES========================");
		Set<Map.Entry<String,Integer>>s=map.entrySet();
		for(Map.Entry<String,Integer>entry :s) {
			System.out.println(entry.getKey()+""+entry.getValue());
		}
		System.out.println("==============KEYS========================");

		Set<String>k=map.keySet();
		for(String ss:k) {
			System.out.println(ss);
		}
		System.out.println("============== VALUES========================");

		Collection<Integer>c=map.values();
		for(Integer i:c) {
			System.out.println(i);
		}
		
	}

}
