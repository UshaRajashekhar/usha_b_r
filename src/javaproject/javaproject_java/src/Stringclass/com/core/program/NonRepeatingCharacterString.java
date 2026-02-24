package Stringclass.com.core.program;

public class NonRepeatingCharacterString {

	public static void main(String[] args) {
		
		String s= "aabbcce";
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(s.indexOf(c)==s.lastIndexOf(c)) {
				System.out.println("not repeated "+c);
				return;
				
			}
		}
		System.out.println("no not repeated character");
		
	}

}
