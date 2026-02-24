package mapconcept;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;


public class SetConcept {

	public static void main(String[] args) {

		Map m=new HashMap();
		m.put(1, 10);
		m.put(2, 20);
		m.put(3, 30);
		m.put(4, 40);
		m.put(5, 50);
		m.put("name", "usha");
		System.out.println(m);
		Set<Map.Entry> s=m.entrySet();
		for(Map.Entry entry:s) {
			System.out.println(entry.getKey()+"-"+entry.getValue());
			
		}
		System.out.println("FETCHING ONLY KEYS");
		Set k=m.keySet();
		for(Object o:k) {
			System.out.println(o);
		}
		System.out.println("FETCHING VALUES");
	
		Collection<Object> value=m.values();
		for(Object o:value) {
			System.out.println(o);
		}
		
		Map<String,String>map=new HashMap();
		map.put("day:1","sunday" );
		map.put("day:2", "monday");
		map.put("day:3","tuesday" );
		map.put("day:4","wednesday" );
		map.put("day:5","thursday" );
		map.put("day:6","friday" );
		map.put("day:7", "satrday");
		System.out.println(map);
		System.out.println("FETCHING BOTH KEYS & VALUES");
		Set<Map.Entry<String, String>> set=map.entrySet();
		for(Map.Entry<String, String> entry:set) {
			System.out.println(entry.getKey()+"="+entry.getValue());
			
		}
		System.out.println("FETCHING ONLY KEYS");
		
		Set<String> s1=map.keySet();
		for(String ss:s1) {
			System.out.println(ss);
			
		}
		System.out.println("FETCHING ONLY VALUES");
		Collection<String>c=map.values();
		for(String st:c) {
			System.out.println(st);
		}
		
		
		Map<Integer,Integer>i=new HashMap();
		i.put(1, 11);
		i.put(2, 22);
		i.put(3, 33);
		System.out.println(i);
		
		Set<Map.Entry<Integer, Integer>>u=i.entrySet();
		for(Map.Entry<Integer, Integer>entry:u) {
			System.out.println(entry.getKey()+"="+entry.getValue());
		}
		
		Set<Integer> Int=i.keySet();
		for(Integer a:Int) {
			System.out.println(a);
			
		}
		Collection<Integer>ck=i.values();
		for(Integer obj:ck) {
			System.out.println(obj);
		}
		

	}

}
