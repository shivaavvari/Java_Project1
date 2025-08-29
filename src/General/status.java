package General;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class status extends Applet {

	@Override
	public void init() {
	
	setBackground(Color.cyan);
	}
	@Override
	public void paint(Graphics g) {
	
	g.drawString("This is an applet window", 10, 20);
	showStatus("this is the status window");
	
	}
	
	
}
