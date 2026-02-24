package practice;

public class TwoD_array {

	public static void main(String[] args) {

		int arr[][]= new int[2][2];
		System.out.println(arr.length);
		arr[0][0]=10;
		arr[0][1]=30;
		arr[1][0]=50;
		arr[1][1]=80;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}
		
		display();
			
		
		
		
		
		

	}
	public static  void display() {
		String s[][]=new String[][] {{"usha","priya","shyamala","rajashekhar"},{"usha","priya"}};
		for(String s1[]:s) {//in for each loop first we convert 2d into 1d array-->here 2d array s[][] convert to 1d array s1[]
			for(String s2:s1) {//after 1d array to value --->s1[] to s2 
				System.out.print(s2+" \t");//here printing (s2)the value of array
			}
			System.out.println();
		}
	}


}
