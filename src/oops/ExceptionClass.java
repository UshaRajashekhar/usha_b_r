package oops;

public class ExceptionClass {
	public static void main(String[] args) {

		String str = null;

		/*try {
			if(str==null) {
			System.out.println(str.length());
			}
			System.out.println("oustside of the line executed....");
		} catch (Exception e) {
			e.printStackTrace();
		}
		int a=10;
		int b=0;
		
		try {
			int c=a/b;
		}catch(Exception e){
			System.out.println("Error: not divisible");
			//e.printStackTrace();
		}
		*/
		try {
			String arr[]=new String[] {"usha","priya"};
			//System.out.println(arr.length);
			arr[4]="raj";
		}catch(Exception e) {
			//e.printStackTrace();
			System.out.println("Array out of bound exception");
		}

	}

}
