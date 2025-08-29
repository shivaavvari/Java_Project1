package General;

import java.applet.Applet;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;


public class marquee2 extends Applet implements Runnable {

	Thread t =null;
	String msg ="This is the new Text";
	int x,y,f;
	boolean stopFlag;
	
	@Override
	public void init() {
	x=10;
	y=5;
	f=2;
	
	
	
	}
	@Override
	public void start() {
    t= new Thread(this);
    t.start();
    stopFlag =false;
		
		
	}
	@Override
	public void stop() {
	t.interrupt();
	
	stopFlag =false;
	
	}
	
	@Override
	public void paint(Graphics g) {
		// TODO Auto-generated method stub

	Font font =  new Font("TimesRoman", Font.BOLD, f);
    g.setFont(font);
    FontMetrics fMetrics = g.getFontMetrics();
    g.drawString(msg, 10, 50);
	int width = fMetrics.stringWidth(msg);
    f+=2;
    if(f>50) f=2;
		
	}
	
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
	for(;;)
		try {
			repaint();
			Thread.sleep(500);
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
	
}
