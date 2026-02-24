package Stringclass;

public class StringReverse1 {

	public static void main(String[] args) {
		String string="my name is usha";
		string=string.toUpperCase();
		String sarr[]=string.split(" ");
		StringBuffer sb=new StringBuffer();
		for(int i=0;i<sarr.length;i++) {
			String words=sarr[i];
			StringBuffer  reversewords=new StringBuffer();
			for(int j=words.length()-1;j>=0;j--) {
				reversewords.append(words.charAt(j));
			}
			sb.append(reversewords);
			if(i<sarr.length-1) {
				sb.append(" ");
			}
		}
		System.out.println(sb.toString());
	
	}

}
