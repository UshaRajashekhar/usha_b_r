package practice;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CountingCharacter {

	public static void main(String[] args) {
		
			String str="thetimesofindia";
		str=str.toUpperCase();
		char ch[]=str.toCharArray();
		HashMap<Character,Integer>map=new HashMap<>();
		for(char c:ch) {
			if(map.containsKey(c)) {
				System.out.println("get key in map :: "+map.get(c));
				map.put(c, map.get(c)+1);
			}else {
				map.put(c, 1);
			}
		}
		// map iteration 
		Set<Map.Entry<Character,Integer>>s=map.entrySet();
		for(Map.Entry<Character,Integer>entry:s) {
			System.out.println(entry.getKey()+"="+entry.getValue());
		}
	}

}
