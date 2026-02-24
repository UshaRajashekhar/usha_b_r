package setinterface;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapEx {
	public static void main(String[] args) {
		SortedMap<Integer, Integer> sm= new TreeMap<>();
		sm.put(1, 50);
		sm.put(3, 500);
		sm.put(4, 800);
		sm.put(2, 70);
		System.out.println(sm);
		Set<Map.Entry<Integer,Integer>>s=sm.entrySet();
		for(Entry<Integer, Integer>entry:s) {
			System.out.println(entry.getKey()+"-"+entry.getValue());
			
			
		}

		TreeMap<Integer, String> tm= new TreeMap<>();
		tm.put(1, "java");
		tm.put(5, "python");
		tm.put(2, "sql");
		tm.put(3, "spring");
		System.out.println(tm);
		
		System.out.println(tm.ceilingEntry(1));

		
	}

}
