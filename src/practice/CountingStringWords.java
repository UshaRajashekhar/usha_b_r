package practice;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CountingStringWords {

	public static void main(String[] args) {

		String string="apple banana apple apple orange greps  pineapple banana ";
		String sarr[]=string.split(" ");
		HashMap<String,Integer>map=new HashMap<>();
		for(String str:sarr) {
			if(map.containsKey(str)) {
				map.put(str, map.get(str)+1);
			}else {
				map.put(str, 1);
			}
		}
		Set<Map.Entry<String,Integer>>s=map.entrySet();
		for(Map.Entry<String,Integer>entry:s) {
			System.out.println(entry.getKey()+"="+entry.getValue());
		}
		
	}

}
