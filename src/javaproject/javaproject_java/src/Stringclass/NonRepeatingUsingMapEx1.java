package Stringclass;

import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonRepeatingUsingMapEx1 {

	public static void main(String[] args) {
		String str="TOMTO";
		str=str.toLowerCase();
		
		Map<Character, Long>  result=str.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity(),  Collectors.counting()));

		/*
		 * for(Map.Entry<Character, Long> entry:result.entrySet()) {
		 * 
		 * if(entry.getValue()==1) { System.out.println("Non-Repeating charater :: "+
		 * entry.getKey()); } }
		 */
		System.out.println(result);
		System.out.println("using java8 for each loop for map");
		result.forEach((k,v)->{
			if(v==1)
		System.out.println(k);
			
		
	});

}
	
}
