package mapconcept;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapEx {

	public static void main(String[] args) {
		Map map=new HashMap<>();
		map.put(1,10);
		map.put(2,20);
		map.put(3,30);
		map.put(null,null);
		map.put(1,10);//Duplicate values are not allowed in hashmap
		map.put("name","usha");

		System.out.println(map);
		System.out.println(map.containsKey(2));
		map.remove(3);
		System.out.println(map);

		System.out.println("--------------------------------");

		
		Map<String,String>a=new HashMap<String,String>();
		a.put("name", "priya");
		a.put("fruite", "Apple");
		a.put("chats", "panipuri");
		System.out.println(a);
		a.putIfAbsent("choclate", "dairymilk");
		System.out.println(a.containsValue("panipuri"));
		System.out.println(a.remove("chats", "panipuri"));
		System.out.println(a);
		



		System.out.println("---------------FETCHING KEY AND VLUES FROM THE MAP USING SET------------");
		Set<Map.Entry<String,String>> a1=a.entrySet();
		
		for(Map.Entry<String,String> entry:a1) {
			System.out.println(entry.getValue()+"->"+entry.getKey());
		}
	

		
	}
	
	
	
	

}
