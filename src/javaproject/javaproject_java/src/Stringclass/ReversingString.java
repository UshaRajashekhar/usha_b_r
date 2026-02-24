package Stringclass;

public class ReversingString {

	public static void main(String[] args) {

		String str=" i want to became a dancer";
		str=str.toUpperCase();
		String strarr[]=str.split(" ");
		StringBuffer sb=new StringBuffer();
		for(int i=0;i<strarr.length;i++) {
			String word=strarr[i];
			StringBuffer reverse=new StringBuffer();
			for(int j=word.length()-1;j>=0;j--) {
				reverse.append(word.charAt(j));
			}
			sb.append(reverse);
			if(i<sb.length()-1) {
				sb.append(" ");
			}
		}
		System.out.println(sb.toString());
	}

}
