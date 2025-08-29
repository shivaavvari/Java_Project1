package General;

import java.applet.Applet;

class TestingThread extends Thread{
	
	Thread minthread, maxthread, normthread;
	int i =0; 
	
	public TestingThread() {
	minthread = new Thread("min");
	minthread.setName("min");
	minthread.setPriority(Thread.MIN_PRIORITY);
	
	maxthread = new Thread("max");
	maxthread.setName("max");
	maxthread.setPriority(Thread.MAX_PRIORITY);
	
	normthread = new Thread("norm");
	normthread.setName("norm");
	normthread.setPriority(Thread.NORM_PRIORITY);
	start();
	}
	
	@Override
	public void run() {
	try {
		for (int i = 0; i < 5; i++) {
			
			System.out.println("Thread \t\t"+ Thread.currentThread())  ;
			Thread.sleep(100);
		}
	} catch (Exception e) {
		// TODO: handle exception
	}
	
	
	
	}
	
	
}

public class TestThread{
	
	public static void main(String s[]) {

		TestingThread t1 =  new TestingThread();
		TestingThread t2 =  new TestingThread();
		TestingThread t3 =  new TestingThread();
		
		
	}
}


