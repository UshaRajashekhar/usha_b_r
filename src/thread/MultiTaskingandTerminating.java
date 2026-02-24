package thread;

class Aone implements Runnable{

	@Override
	public synchronized void run() {
		for(int i=0;i<=5;i++) {
			System.out.println("Aone Thread class "+i);
		}
		
	}
	
}
class Atwo extends Thread{
	public synchronized void run() {
		int age=20;
		for(int i=0;i<=5;i++) {
			if(age>=18) {
				System.out.println("Eligble for vote "+i);
			}
		}
		
		
	}
}

public class MultiTaskingandTerminating {

	public static void main(String[] args) {
		Aone one =new Aone();
		Thread t=new Thread(one);
		Atwo two=new Atwo();
		Thread t1=new Thread(two);
		t.start();
		
		t1.start();
	}

}
