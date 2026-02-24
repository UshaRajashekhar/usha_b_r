package Stringclass;

public class FindingHighestSubString {

	public static void main(String[] args) {

		String strArr = "hi hellohellohellohi i am java a java developer  ";
		String sArr[] = strArr.split(" ");

		String s2 = sArr[0];

		for (int i = 0; i < sArr.length; i++) {

			if (sArr[i].length() > s2.length()) {
				s2 = sArr[i];
			}
		}
		System.out.println("largest subString/String in Given String :: " + s2);
	}
}
