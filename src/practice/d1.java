package practice;

public class d1 {

	public static void main(String[] args) {
//UNDERSCORE OPERATOR
		//int i=_123_45;
		//int j=ob_234;
		int a=123_243_00;
		int f=123_23;
		//System.out.println(i+ "\t" +j);
		System.out.println(a+ " \t " +f);

		//INCREEMENT AND DECREEMENT
		int x=10;
		int y=-x;//minus unary
		System.out.println(y);
		
		int b=10;
		System.out.println(++b);//pre-increment--->ans:11
		System.out.println(b++);//post-increment--->ans:11
		System.out.println(b);//after PI it becomes 12;
		
		System.out.println(--b);//pre-decrement--->11
		System.out.println(b--);//post-decrement--->11
		System.out.println(b);//10;
		int c=5;
		System.out.println(b++*++c);//10*6=60
		System.out.println(b*c++);//11*6=66;
		System.out.println(c);//7
		
		int d=5,e;
		e=++d+d++ + --d + d--;//6+6+6+6=24
		System.out.println("d= "+d);//5
		System.out.println("e= "+e);//24
		
		//USING FOR-LOOP
		int n=10;
		for(n=10;n>0;n--) {
			System.out.println(n);
			
			//STRING CONCATINATION
			
			System.out.println("add"+123);
			System.out.println(12+"add");
			System.out.println(10+20+"add");
			System.out.println("add"+10+10+"twenty");
			System.out.println("add"+(10+20)+"thirty");
			System.out.println("Hello! "+"\n"+"welcome to java course");






		}









	}

}
