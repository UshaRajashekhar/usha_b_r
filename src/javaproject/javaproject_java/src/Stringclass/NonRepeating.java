package Stringclass;

public class NonRepeating {

	public static void main(String[] args) {

		String s="java";
		char[] c=s.toCharArray();
		StringBuffer sb=new StringBuffer();

		for(char ch:c) {
			if(s.lastIndexOf(ch)==s.indexOf(ch)) {
				System.out.println(ch);
				sb.append(ch);
			}
		}
		System.out.println(sb.toString());
	}

}
