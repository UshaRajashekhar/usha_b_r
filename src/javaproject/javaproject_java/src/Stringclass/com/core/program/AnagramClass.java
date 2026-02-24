package Stringclass.com.core.program;

import java.util.Arrays;

public class AnagramClass {

	public static void main(String[] args) {

		String str="school master";
		String s="the classroom";
		
		/*if(str.length()!=s.length()) {
			System.out.println("not anagram");
		}*/
		
		char ch[]=str.toCharArray();
		char c[]=s.toCharArray();
		Arrays.sort(ch);
		Arrays.sort(c);
		if(Arrays.equals(ch, c)) {
			System.out.println(str +" and "+s+" ara anagram");
		}else {
			System.out.println("not anagrams");
		}
	}

}
