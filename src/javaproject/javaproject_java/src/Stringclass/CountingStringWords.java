package Stringclass;

public class CountingStringWords {

	public static void main(String[] args) {

		String str = "I am a java developer";
		String s[] = str.split(" ");
		int count = 0;
		// for(int i=0;i<s.length;i++) {
		for (String ss : s) {
			if (ss.length() > 0) {
				count++;
			}
		}
		System.out.println(count);
		
	
		}
}
