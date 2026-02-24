package Stringclass;

import java.util.HashMap;
import java.util.Map;

public class NonRepeatingUsingMap {

	public static void main(String[] args) {
		
		String str="tomto";
		//char[] ch=str.toCharArray();
		
		Map<Character, Integer> map= new HashMap<>();
		
		for(char c:str.toCharArray()) {
			
			/*if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}else {
			map.put(c, 1);
			}*/
			
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		
		
		System.out.println(map);
		
		for(Map.Entry<Character, Integer> entry:map.entrySet()) {
			if(entry.getValue()==1) {
				System.out.println("No-repeat charater is :: "+entry.getKey() +": "+entry.getValue());
			}
		}
		
		
		

	}

}
