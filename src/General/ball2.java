package General;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class ball2 extends Applet implements Runnable {
  Thread t=null;
  boolean stopflag;
  
   int bx, by,bdia=50;
   int mx=400, my=200;
   int incx=10, incy=10;

	
	@Override
	public void init() {
		// TODO Auto-generated method stub
		super.init();
	}
	
	@Override
	public void start() {
   t = new Thread(this);
   stopflag =false;
  t.start();
		
		
	}
	
	
	@Override
	public void stop() {

		t.interrupt();
		stopflag = true;
		
	}
	
	
	
	@Override
	public void paint(Graphics g) {
		// TODO Auto-generated method stub
        g.setColor(Color.BLACK);
		g.fillOval(bx, by, bdia, bdia);
	
	}
	
	
public void run() {
		
	for(;;)
	{
		try {
			repaint();
			Thread.sleep(50);
			bx += incx;
			if(bx>mx||bx<10)
			{  
				incx *= -1;
				bx += 2* incx;
			}
			by += incy;
			if(by>mx||by<1)
			{  
				incy *= -1;
				by += 2* incy;
			}
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
	
	
	}
}


