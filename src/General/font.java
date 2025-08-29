package General;

import java.applet.Applet;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;

import javax.security.auth.x500.X500Principal;

public class font extends Applet{

	@Override
	public void paint(Graphics g) {
   	
   String    fontlist[] =  GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames(); 
	
	for (int i = 0; i < fontlist.length; i++) {
	
		 Font f = new Font(fontlist[i], Font.BOLD,16+i*4);
		 g.setFont(f);
		 g.drawString(fontlist[i]+(16+i*4)+"point",5,i*35+20);
		
	};
	
}

}
