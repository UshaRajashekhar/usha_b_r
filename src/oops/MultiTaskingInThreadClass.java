package oops;
class Calculate implements Runnable{
int age;
String name;
	@Override
	public void run() {
		age=22;
		name="usha";
		System.out.println(age+"\t"+name);
	}
}
  class Display extends Calculate{
	public void run() {
	Display d=new Display();
	try {//here this thread block  will start after 2sec of first thread execution...
		Thread.sleep(2000);
	}catch(Exception e){
		
	}
	d.age=23;
	d.name="Akanksha";
	System.out.println(d.age+"\t"+d.name);
	}
}
public class MultiTaskingInThreadClass {

	public static void main(String[] args) {
		
		
		Calculate c=new Calculate();
		Display d=new Display();
		
		Thread t=new Thread(c);
		Thread t1=new Thread(d);
		t.start();
		t1.start();

	}

}
