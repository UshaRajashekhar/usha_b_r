package oops;
class Unsafe implements Runnable{

	String str;
	
	public  void   run() {
		
		for(int i=0;i<=5;i++) {
			try {
				Thread.sleep(1000);
			System.out.println("i vale is - "+i);
			}catch(Exception e) {
				
			}
		}
		
	}

}

public class UnsafeThread {

	public static void main(String[] args) {
		Unsafe u=new Unsafe();
		Thread t=new Thread(u);
		Thread t1=new Thread(u);
		t.start();
		t1.start();

		
		
	}

}
