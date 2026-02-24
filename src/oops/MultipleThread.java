package oops;

class Multitasking implements Runnable{

	@Override
	public void run() {

		for(int i=0;i<=5;i++) {
			System.out.println(i);
			display();
		}
		try {
			Thread.sleep(20000);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	void display() {
		for(int i=1;i<=5;i++) {
			System.out.println(i);

		}
	}
	
}
public class MultipleThread {

	public static void main(String[] args) {
		Multitasking obj=new Multitasking();
		Multitasking m=new Multitasking();
		Thread t=new Thread(obj);
		Thread t1=new Thread(m);
		t.start();
		t1.start();

	}

}
