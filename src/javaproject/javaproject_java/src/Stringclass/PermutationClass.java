package Stringclass;

public class PermutationClass {

	public static void main(String[] args) {
		String s="abcd";
		permute(s,"");
	}
	private static void permute(String s, String prefix) {

		if(s.isEmpty()) {
			System.out.println(prefix);
		}else {
			for(int i=0;i<s.length();i++) {
				String result=s.substring(0, i)+s.substring(i+1);
				System.out.println("subString result is ::"+result);
				permute(result,prefix+s.charAt(i));
			}
		}
	}

}
