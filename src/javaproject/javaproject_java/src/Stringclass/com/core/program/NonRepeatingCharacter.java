package Stringclass.com.core.program;

public class NonRepeatingCharacter {

	public static void main(String[] args) {

		String str="learning java programming language";
		char c[]=str.toCharArray();
		StringBuffer sb= new StringBuffer();
		for(char ch:c) {
			if(str.lastIndexOf(ch)==str.indexOf(ch))
				System.out.println(ch);
				sb.append(ch);
		}
				System.out.println(sb.toString());
		
				
	}

}
