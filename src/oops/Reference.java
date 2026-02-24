package oops;



public class Reference {
	
		int temp;
		int b;
		int a;
			
			void show(Reference r) {
				int result = r.a*r.b;
				System.out.println(result);
				r.temp=r.b;
				r.b=r.a;
				r.a=temp;
				System.out.println(temp+"\t"+r.a+"\t"+r.b);
				
				
				
			}
		
	public static void main(String[] args) {
		Reference r=new Reference();
		r.a=10;
		r.b=20;
		r.show(r);
		
		System.out.println("before call by reference "+r.temp+"\t"+r.a+"\t"+r.b);
	}

}
