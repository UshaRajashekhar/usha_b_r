package practice;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CountingWords {

	public static void main(String[] args) {

		String str="red blue red orange red blue yellow yellow red pink yellow blue";
		String s[]=str.split(" ");//(" ") one space between quotes will print word after another word
	//	String s[]=str.split("");//without space it will print single letter of each words like char array
		//char ch[]=str.toCharArray();		
		for(String sobj:s) {
			//System.out.println(sobj);
		}
		HashMap<String,Integer>hm=new HashMap();
		for(String string:s) {
			if(hm.containsKey(string)) {
				hm.put(string, hm.get(string)+1);
			}else {
				hm.put(string, 1);
			}
		}
		Set<Map.Entry<String,Integer>>set=hm.entrySet();
		for(Map.Entry<String,Integer>entry:set) {
			System.out.println(entry.getKey()+":"+entry.getValue());
		}
//System.out.println(hm);
	}

}
