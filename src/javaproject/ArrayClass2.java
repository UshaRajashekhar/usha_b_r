package javaproject;

public class ArrayClass2 {
	

	public static void main(String[] args) {
		char ch[]=new char[] {'a','b','c'};
		
		display(ch);
		System.out.println("------------------");
		//or
		display(new char[] {'a','b','c'});
		
		int s[]= {1,2,3};
		show(new int[]{1,2,3});
		
		
		
		
	
		
	}
	public static void display(char ch[]) {
		for(char c:ch) {
			System.out.println(c);
			
	}
			
		}
	public static void show(int s[]) {
		for(int i=0;i<s.length;i++) {
			System.out.println(s[i]);
		}
	}

}
