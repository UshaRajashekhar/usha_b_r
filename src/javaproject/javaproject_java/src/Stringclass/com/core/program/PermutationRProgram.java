package Stringclass.com.core.program;

public class PermutationRProgram {

	public static void main(String[] args) {
		String str="abc";
		permute(str, "");
	}
	private static void permute(String str, String prefix) {
		if(str.isEmpty()  ) {
			System.out.println("It's empty:: "+prefix);
		}else {
			for(int i=0; i<str.length();i++) {
				String rem=str.substring(0, i) + str.substring(i+1);
				permute(rem, prefix+str.charAt(i));
			}
		}
	}
}
