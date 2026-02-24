package javaproject;

public class ArrayDimenstion {

	public static void main(String[] args) {

		int arr[][]=new int[3][3];//declaring 3D array
		arr[0][0]=10; arr[0][1]=20; arr[0][2]=500;//initializing
		arr[1][0]=30; arr[1][1]=40;arr[1][2]=600;
		arr[2][0]=50; arr[2][1]=60;arr[2][2]=200;
		
		for(int row[] :arr) {
			for(int col:row) {
				System.out.print(col+"\t");

			}
			System.out.println();

		}
		//command line arguments
		
		String str[][]= {args};
		System.out.println(str.length);
		System.out.println("==============using for-each========================");

		for(String s[]:str) {
			for(String s1:s) {
				System.out.print(s1+"\t");
			}
			System.out.println();
		}
		System.out.println("==============using for-loop========================");
		for(int i=0;i<str.length;i++) {
			for(int j=0;j<str[i].length;j++) {
				System.out.print(str[i][j]+"\t");

			}
			System.out.println();
		}		



	}

}
