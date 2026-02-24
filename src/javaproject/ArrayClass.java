package javaproject;

public class ArrayClass {

	public static void main(String[] args) {

		int a[];//array declaration
		a=new int[5];//construction
		//Array Initialization
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
		

		System.out.println("=====Length of the array=======");
		System.out.println(a.length);
		System.out.println("=====Array elements=======");
		System.out.println(a[0]);
		System.out.println(a[2]);
		System.out.println(a[4]);
		//System.out.println(a[5]);//RTE bcz of index 5 out of bounds for lenght 5
		
		

		System.out.println("=====accessing elements using for loop=======");
		//for(int i=0;i<=a.length;i++)RTE;
		for(int i=0;i<a.length;i++) {//here also condition should be less than of array length otherwise its show RTE
			System.out.println(a[i]);

		}
		System.out.println("=====accessing elements using for-eachLoop=======");
		for(int b:a) {
			System.out.println(b);

		}
		System.out.println("=====String array====");
		String s[]= {"usha","priya"};//here we initializing array without construction
		System.out.println(s[0]);
		for(int i=0;i<s.length;i++) {
			System.out.println(s[i]);

		}
		System.out.println("===============");
		
		//String s1[]= new String[5] {};//can't mention size when initialization is provide
		String s1[]= new String[] {"usha","priya","raj","shyamala"};//initializing array with construction
		for(int i=0;i<s1.length;i++) {
			System.out.println(s1[i]);
		}
		


		

		for(int i=5-1;i<a.length;i--) {
			System.out.println(a[i]);

		}

	}

}
