package oops;

public class CallbyReference {
	int num;
	void dsiplay(int a) {
		a=num+10;
		System.out.println(a);

	}
	void show(CallbyReference c) {
		c.num=c.num*5;
		System.out.println(c.num);
	}
		
	
	

	public static void main(String[] args) {
		int num=30;
		CallbyReference c=new CallbyReference();
		c.num=c.num+num;
		System.out.println(num);
		System.out.println(c.num);
		c.dsiplay(num);
		
		c.show(c);
		System.out.println(c.num);
		

		
		

	}

}
