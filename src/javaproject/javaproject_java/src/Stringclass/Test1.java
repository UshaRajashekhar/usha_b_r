package Stringclass;


public class Test1 {
/*	public enum Birds{
		PEACOCK,PARROT,PIGEN;
	}
	public enum Color{
		RED,BLUE,ORANGE,YELLOW;
	}
*/
	public static void main(String[] args) {
/*
		for(Birds b:Birds.values()) {
			//System.out.println(b);
			System.out.println(b+""+b.ordinal());
		}
		System.out.println("=================");
		for(Color c:Color.values()) {
			//System.out.println(c);
			System.out.println(c+"="+c.ordinal());

		}
		
		*/
		String str="dont stop until you are proud";
		String sarr[]=str.split(" ");
		StringBuilder sb= new StringBuilder();
		for(int i=0;i<sarr.length;i++) {
			String words=sarr[i];
			StringBuilder reverse= new StringBuilder();
			for(int j=words.length()-1;j>=0;j--) {
				reverse.append(words.charAt(j));
			}
			sb.append(reverse);
			if(i<sarr.length-1) {
				sb.append(" ");
			}
		}
		System.out.println(sb.toString());
	}

}
