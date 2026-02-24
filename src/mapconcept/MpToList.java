package mapconcept;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class MpToList {

	public static void main(String[] args) {
		HashMap<Integer,Integer> map=new HashMap<>();
		map.put(10, 100);
		map.put(20, 200);
		map.put(30, 300);
		map.put(40, 400);
		System.out.println(map);
		
		Set<Integer> s=map.keySet();
		List<Integer>list=new ArrayList<>(s);
		System.out.println(list);
		List<Integer> l=new ArrayList<>(map.values());
		System.out.println(l);
		}

}
