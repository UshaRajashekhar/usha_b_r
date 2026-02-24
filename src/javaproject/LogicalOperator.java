package javaproject;

public class LogicalOperator {

	public static void main(String[] args) {
		System.out.println("=====OR Operator====");
        System.out.println(true || true);//true.
		
		System.out.println(true|| false);//true
		
		System.out.println(false || true);//true
		
		System.out.println(false || false); //false  
		
		int a=10;
		int b =20;
		System.out.println(a>=b||a==b);
		System.out.println(a<b || a>b);

		
		System.out.println("====AND Operator====");
		System.out.println(true && true);//true
		System.out.println(true && false);//false
		System.out.println(false && true);//false
		System.out.println(false && false);//false
		int i=20;
		int j=40;
		System.out.println(i==j &&i<j);//false
		System.out.println(i<j && i!=j);//true
		
		System.out.println("====NOT Operator====");
		System.out.println(!true);//false
		System.out.println(!false);//true

		int k=10;
		//System.out.println(!k); //CTE only boolean type.
		
		//System.out.println(!a===10); //CTE 
		
		System.out.println(!(k==10));
		
		
		

		

		
		
		
	}

}
