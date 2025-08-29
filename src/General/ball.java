package General;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class ball extends Applet implements Runnable{

	Thread t=null;
	boolean stopflag; 
	int bx,by,bdia=50;
	int incx=10 ;
	int incy=10 ;
	
	int mx=400;
	int my=200;
	 
	
	@Override
	public void start() {
		// TODO Auto-generated method stub
	   	t = new   Thread(this);
		t.start();
		stopflag =false;
			}
	@Override
	public void stop() {
		// TODO Auto-generated method stub
		t.interrupt();
		stopflag=true;
		
	}
	
	@Override
	public void paint(Graphics g) {
		// TODO Auto-generated method stub
		
		g.setColor(Color.BLUE);
		g.fillOval(bx,by, bdia, bdia);
		
		
	}
	
	
	
	@Override
	public void run() {
	for(;;)
		{

			try {
				Thread.sleep(50);
			
				repaint();
				
				bx+=incx;
				if(bx>mx || bx<10)
				{
				   incx *= -1;
				   bx+=2 * incx;
				}
				by+=incy;
				if(by>mx || by<1)
				{
				   incy *= -1;
				   by+=2 * incy;
				}
				
					}
				catch (Exception e) {
				// TODO: handle exception
			}
			
		}
		
		
		
		
	}

}
