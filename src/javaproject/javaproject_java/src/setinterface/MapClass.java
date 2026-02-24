package setinterface;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class MapClass {
	public static <T> void generic(List<T> t) {
		System.out.println("fetching values using generic list");
		for(T set:t) {
			System.out.println( set);
		
	}
	}
	public static <T> void  genericset(Set<Map.Entry<T,T>> t){
		System.out.println("fetching values using generic set");

		for(Map.Entry<T,T> entry:t) {
			System.out.println(entry.getKey()+":"+entry.getValue());
		}
		
	}
	public static void main(String[] args) {
		Map<Integer,String> map=new HashMap<>();
		map.put(1, "book");
		map.put(2, "bag");
		map.put(3, "bottle");
		map.put(4, "box");
		Set<Map.Entry<Integer,String>>set= map.entrySet();
		for(Map.Entry<Integer,String> entry:set) {
			System.out.println(entry.getKey() +"->"+entry.getValue());
		}
		Set<Integer> s=map.keySet();
		Collection<String> c = map.values();
		
		
		List<Integer> list=new ArrayList<>(s);
		System.out.println(list);
		List<String> list1=new ArrayList<>(c);
		System.out.println(list1);
		generic(list);
		generic(list1);
		//generic(set,s);

	}

}
