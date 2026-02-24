package Stringclass;

public class SR {

	public static void main(String[] args) {

		String s="dont stop until you are proud";
		String ss[]=s.split(" ");
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<ss.length;i++) {
			String originalword=ss[i];
			StringBuilder reverse=new StringBuilder();
			for(int j=originalword.length()-1;j>=0;j--) {
				reverse.append(originalword.charAt(j));
				
			}
			sb.append(reverse);

			if(i<sb.length()-1) {
				sb.append(" ");
			}
		}
		System.out.println(sb.toString());
	}

}
