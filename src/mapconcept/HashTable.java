package mapconcept;

import java.util.Hashtable;
import java.util.Map;

public class HashTable {

	public static void main(String[] args) {

		Map map=new Hashtable();
		map.put(1, 3);
		map.put(10, 20);
		map.put(1, 3);//duplicates are not allowed
		//map.put(null, null);//Hashtable can not store null values
		map.put("orange","banana");
		map.put("Kannnada","english");
		map.put(2, 3);
		map.put(30, 30);
		map.put("","");

		System.out.println(map);
		System.out.println(map.containsKey(30));
		map.remove("orange");
		System.out.println(map);
		System.out.println(map.containsKey(""));
		map.putIfAbsent("god", "ShivaShakti");
		System.out.println(map);



	}

}
