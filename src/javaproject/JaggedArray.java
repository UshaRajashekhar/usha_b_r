package javaproject;



public class JaggedArray {

	public static void main(String[] args) {

		int Jagged[][]= {{10,20,30},{20,45,62,45,10},{10,85,74}};
		
		for(int i[]:Jagged) {
			for(int v:i) {
				System.out.print(v+"\t");

			}
			System.out.println();

		}
		System.out.println("----------------------------------------");

		String Jaggedarr[][]= {{"white","pink"},{"red","orange","skyblue"},{"purple"},{"black","blue"}};
		for(int i=0;i<Jaggedarr.length;i++) {
			for(int j=0;j<Jaggedarr[i].length;j++) {
				System.out.print(Jaggedarr[i][j]+"\t");
				
			}
			System.out.println();
		}
		
		
	


	}

}
