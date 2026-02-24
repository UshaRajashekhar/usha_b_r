package string;

import java.util.HashMap;

public class Class2 {

	public static void main(String[] args) {

		String str="i am learning java ";
		char ch[]=str.toCharArray();
		HashMap<Character,Integer>map=new HashMap<>();
		for(char s:ch) {
			if(map.containsKey(s)) {
				map.put(s, map.get(s)+1);
				
			}else {
				map.put(s, 1);
			}
		}
		System.out.println(map);
		
	}

}
