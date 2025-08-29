package General;



class testingthread2 extends Thread {
	
	Thread minthread, maxthread, normthread;
	
	public testingthread2() {
		// TODO Auto-generated constructor stub
	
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
			
			System.out.println(Thread.currentThread());
			
			
		}
		
	} catch (Exception e) {
		// TODO: handle exception
	}
	
	
	
	}
	
}


public class TestThread2 {

	public static void main(String[] args) {
		
		testingthread2  t1 = new testingthread2();
		testingthread2  t2 = new testingthread2();
		testingthread2  t3 = new testingthread2();
		testingthread2  t4 = new testingthread2();		
	}
	
}
