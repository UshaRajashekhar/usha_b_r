package thread;

public class GroupThread implements Runnable  {

	public static void main(String[] args) {
		GroupThread classobj=new GroupThread();
		ThreadGroup groupobj=new ThreadGroup("Group1");
		Thread t=new Thread(groupobj,classobj,"Thread-1");
		Thread t1=new Thread(groupobj,classobj,"Thread-2");
		Thread t2=new Thread(groupobj,classobj,"Thread-3");
		ThreadGroup groupobj1=new ThreadGroup("Group2");
		Thread t3=new Thread(groupobj1,classobj,"Thread-4");
		Thread t4=new Thread(groupobj1,classobj,"Thread-5");
		t.start();
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		System.out.println("Parrent of groupthread ::"+ groupobj.getParent());
		System.out.println("Parrent of thread ::"+ t.getThreadGroup());
		System.out.println("number of threads active in this group ::"+groupobj.activeCount()+"\t"+		groupobj.activeGroupCount());
		System.out.println("number of threads active in this group ::"+groupobj1.activeCount());
		System.out.println("number of group active ::"+ groupobj1.activeGroupCount());

		System.out.println("number of group active ::"+ groupobj.activeGroupCount());
		System.out.println(t3.getName()+"\t"+Thread.activeCount());
		

	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}

}
