package practice;

public class FibonaciPractice {
	public static int fibonaci(int a) {
		if(a==0) {
			return 0;
		}else if(a==1) {
			return 1;
		}else {
			return fibonaci(a-1)+fibonaci(a-2);
		}
	}
	
	

	public static void main(String[] args) {

		int terms=10;
		for(int i=0;i<terms;i++) {
			System.out.println(fibonaci(i)+"");
		}
		
	}

}
