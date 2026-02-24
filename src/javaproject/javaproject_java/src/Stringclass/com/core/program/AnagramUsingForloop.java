package Stringclass.com.core.program;

public class AnagramUsingForloop {

	public void display(String s1,String s2) {
		int sum1=0;
		int sum2=0;
		for(int i=0;i<s1.length();i++) {
			sum1+=s1.charAt(i);
		}
		for(int j=0;j<s2.length();j++) {
			sum2+=s2.charAt(j);
			
		}
		if(sum1==sum2){
			System.out.println("String is anagram");
		}else {
			System.out.println("String is not a anagram");
		}
	}
	public static void main(String[] args) {
		AnagramUsingForloop obj=new AnagramUsingForloop();
		obj.display("ram","mar" );
		
	
		
	}

}
