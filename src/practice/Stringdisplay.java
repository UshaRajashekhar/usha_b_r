package practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Stringdisplay {

	public static void main(String[] args) {

		String str="javajeejme";
		String s="JAVA jee java JME java Spring Spring BOOT";
		s=s.toUpperCase();
		
	 String wordArr[]=	s.split(" ");
	 
	 List<String> list= new ArrayList<>();
	 if(!list.contains(wordArr)) {
		list.add(s);
	 }
	 System.out.println(list);
	 //int count =0;
	 Map<String , Integer> mapWordCount= new HashMap<>();
	 for(String sobj: wordArr) {
		 
		 if(mapWordCount.containsKey(sobj)) {
		   mapWordCount.put(sobj, mapWordCount.get( sobj)+1);
		
			 
		 }else {
			  mapWordCount.put(sobj, 1);
		 }
		 
	 }
	 
	 System.out.println(mapWordCount);
	 
	 
	// System.out.println(list);
				
	/*	char[]ch=str.toCharArray();
		HashMap<Character,Integer>map=new HashMap<>();
		
		for(char c:ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}else {
				map.put(c, 1);
			}
			System.out.println(c);
		}
		//System.out.println(map);
		Set<Map.Entry<Character , Integer>> s=map.entrySet();
		for (Map.Entry<Character , Integer> entry: s) {
			System.out.println(entry.getKey()+"= "+entry.getValue());
			
		}*/
	}

}
