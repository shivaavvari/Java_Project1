package General;

import java.applet.Applet;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Event;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;



public class check2 extends Applet{

	final String str8 ="8";
	final String str16 ="16";
	final String str24 ="24";
	final String str32 ="32";
private Integer intFontsize;

	public static void main(String[] args) {
		
		Frame f = new Frame();
		f.add("center",  new check());
	}
	
	public check2() {
	CheckboxGroup  cbg = new CheckboxGroup();
	add(new Checkbox(str8));
	add(new Checkbox(str16));
	add(new Checkbox(str24));
	add(new Checkbox(str32));
     intFontsize = new Integer(str8);  
	}
	
	@Override
	public void paint(Graphics g) {
		// TODO Auto-generated method stub
		super.paint(g);
Font f = new Font("TimesRoman",Font.BOLD,intFontsize.intValue());
g.setFont(f);
g.drawString("Hello World ", 10, 50);
	
	
	}
	

	@Override
	public boolean action(Event evt, Object what) {
	
		Checkbox checkbox = (Checkbox)evt.target;
		 intFontsize =  Integer.valueOf(checkbox.getLabel());		
	    repaint();	
		return true;
		
	}
	
	
	
	
}
