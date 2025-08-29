package General;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;

public class marquee extends Applet implements Runnable {
 Thread t=null;
 int x,y,f;
 String msg="This is the Growing marquee";
 boolean stopFlag;
 
 @Override
	public void init() {
    setBackground(Color.blue);
    setForeground(Color.CYAN);
    
    x=100;
    y=50;
    f=2;
 }
 @Override
	public void start() {
     t = new Thread(this);
     t.start();
     stopFlag = false;
 
 }
 @Override
	public void stop() {
   t.interrupt();
   stopFlag =true;
	 
	}
	
	@Override
		public void paint(Graphics g) {
			// TODO Auto-generated method stub
		

	       Font newFont = new Font("TimesRoman",Font.BOLD,f);
	       g.setFont(newFont);
	       FontMetrics fm = g.getFontMetrics();
	       int width  = fm.stringWidth(msg);
	       g.drawString(msg, 50, 100);

	       f+=2;
	       if(f>50) f=2;
	
	
	
	}
	
	
	
	
	
	
	
	
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(;;)
		{
			try {
				repaint();
				Thread.sleep(100);
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}

}
