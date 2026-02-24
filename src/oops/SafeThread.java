package oops;

class Safe implements Runnable {
	int a = 10;
   
	@Override
	public synchronized void run() {
		String str=Thread.currentThread().getName();
try {
	
	if(a>=10) {
		for(int i=0;i<=5;i++) {
			Thread.sleep(2000);

			System.out.println("greatter "+ i + str);

		}
	}
}catch(Exception e) {
	e.printStackTrace();
	
}
		
	}

}

public class SafeThread {

	public static void main(String[] args) {
		Safe s=new Safe();
		Thread t1=new Thread(s);
		Thread t2=new Thread(s);
		//t1.setName("usha");
		t1.start();
		t2.start();
	}

}
