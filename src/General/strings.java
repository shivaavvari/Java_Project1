package General;

import java.applet.Applet;
import java.awt.Graphics;
import java.util.Date;

public class strings extends Applet{


	public void paint(Graphics g) {
	
	  Date now;
	  now = new Date();
	  String then;
	  then = now.toString();	
	  g.drawString("Todays date is :"+then, 10, 10);	

}
}
