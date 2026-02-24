package practice;

public class Array {

	public static void main(String[] args) {

		System.out.println("one dimenstional array");
		int a[]=new int[2];
		a[0]=10;
		a[1]=20;
		//a[2]=30;//length out bound exception
		System.out.println(a[1]);
		for(int i:a) {
			System.out.println(i);
		}
		int i[]= {10,20};
		for(int j:i) {
			System.out.println(j);

		}
		
		int b[][]= {{1,2},{3,4},{6,8}};
		for(int k=0;k<b.length;k++) {
			for(int l=0;l<b[k].length;l++) {
				System.out.print(b[k][l]+"\t");

			}
			System.out.println();
		}
		
		
		System.out.println("**************************");
		
		int ur[][]=new int[][]{{10,20,36},{53,25},{36,89},{87,30}};
		for(int p[]:ur) {
			for(int j:p) {
				System.out.print(j+"\t");
			}
			System.out.println();
		}
		
		
	}

}
