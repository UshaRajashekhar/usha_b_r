package mapconcept;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class MapMerge {

	public static void main(String[] args) {

		HashMap<Integer,Integer> map=new HashMap<>();
		map.put(10, 100);
		map.put(20, 200);
		map.put(30, 300);
		map.put(40, 400);
		System.out.println(map);
		
		HashMap<Integer,Integer> hm2=new HashMap<>();
		hm2.put(50, 500);
		hm2.put(60, 600);
		hm2.put(70, 700);
		hm2.put(80, 800);
		System.out.println(hm2);

		map.putAll(hm2);
		System.out.println(map);
		
		Set<Integer>set =new HashSet<>(map.keySet());//accessing keys from the map using hashset
		System.out.println(set);

		Set<Integer> key=hm2.keySet();//accessing keys from the map using set only
		System.out.println(key);
		
		Set<Integer> s1=new HashSet<>(map.values());
		System.out.println(s1);
		
		

	}
	
}
