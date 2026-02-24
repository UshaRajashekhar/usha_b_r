package mapconcept;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapEx {

	public static void main(String[] args) {

		TreeMap<String, String>  map=new TreeMap<>();
		map.put("p", "peace");
		map.put("p", "patience");
		map.put("s", "silence");
		map.put("s", "spiritual");
		System.out.println(map);
		System.out.println("====================");
		//output:{p=patience, s=spiritual} tree map override the method it can not take duplicate key twice.
		map.put("a", "ambition");
		map.put("b", "actress");
		map.put("c", "singer");
		map.put("d", "singer");
		//map.put(null, null);
		
		System.out.println(map);
		//output:{a=ambition, b=actress, c=singer, d=singer, p=patience, s=spiritual} here same value printed twice with different key 
		System.out.println("========Celing============");

		System.out.println(map.ceilingEntry("a"));
		System.out.println(map.ceilingEntry("e"));
		System.out.println(map.ceilingEntry("v"));
		System.out.println(map.ceilingKey("k"));
		System.out.println("=========flooring===========");
		System.out.println(map.floorEntry("p"));
		System.out.println(map.floorEntry("i"));
		System.out.println(map.floorEntry("z"));
		System.out.println(map.floorKey("w"));
		System.out.println(map.firstKey());//returns first key that is currently in map

		System.out.println(map.lastKey());////returns last key that is currently in map
		System.out.println("========fetching keys & values from map using set and collection============");

		Set<Map.Entry<String,String>>s= map.entrySet();
		System.out.println(s);
		Set<String>set=map.keySet();
		System.out.println(set);
		Collection<String>col=map.values();
		System.out.println(col);

		System.out.println("========fetching keys & values from map using List============");

		List<Map.Entry<String,String>>list=new ArrayList<>(map.entrySet());
		System.out.println(list);
		
		for(Map.Entry<String,String> entry:list) {
			System.out.println(entry.getKey()+":"+entry.getValue());
		}
		List<String>list1=new ArrayList<>(map.keySet());
		System.out.println(list1);

		List<String>list2=new ArrayList<>(map.values());
		System.out.println(list2);

		





	}

}
