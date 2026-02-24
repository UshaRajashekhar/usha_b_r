package Stringclass;
public class Stringreverse {
	public static void main(String[] args) {
		String str="usha priya shyamala rajashekhar";
		str=str.toUpperCase();
		String s[]=str.split(" ");
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<s.length;i++) {
			String words=s[i];
			StringBuilder reverse=new StringBuilder();
			for(int j=words.length()-1;  j>=0;j--) {
				reverse.append(words.charAt(j));
			}
			sb.append(reverse);
			if(i<s.length-1) {
				sb.append(" ");
			}
		}
		System.out.println(sb.toString());
	}
}
