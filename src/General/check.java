package General;

import java.applet.Applet;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Event;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;

public class check extends Applet {

	final String str8 ="8";
	final String str16 ="16";
	final String str24 ="24";
	final String str32 ="32";
	
	
	Integer intFontSize;
	
	public static void main(String[] args) {
		Frame f = new Frame("CheckBoxes");
		f.add("center",new check());	
			}




public check() {
CheckboxGroup checkboxGroup  = new CheckboxGroup();

add(new Checkbox(str8));

add(new Checkbox(str16));

add(new Checkbox(str24));

add(new Checkbox(str32));
	
intFontSize = new Integer(str8);	
	
}

@Override
public boolean action(Event evt, Object what) {
if(evt.target instanceof Checkbox)
{
	Checkbox checkbox = (Checkbox)evt.target;
	intFontSize = Integer.valueOf(checkbox.getLabel());
	repaint();
	
}
return true;
}

@Override
public void paint(Graphics g) {
Font f =  new Font("TimeRoman",Font.BOLD,intFontSize.intValue());
g.setFont(f);
g.drawString("Hello World", 50, 75);
	
	
}
	
	
}
