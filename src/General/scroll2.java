package General;

import java.applet.Applet;
import java.awt.Event;
import java.awt.Label;
import java.awt.Scrollbar;
import java.awt.TextField;

public class scroll2  extends Applet {

	Scrollbar s = new Scrollbar(Scrollbar.HORIZONTAL,0,0,50,100);
	Label l = new Label("Please enter your tax-rate");
	TextField t = new TextField("50%");
	
	@Override
	public void init() {
	
	add(s);
	add(l);
	add(t);
	}
	
	@Override
	public boolean handleEvent(Event evt) {
	
	if (evt.target instanceof Scrollbar)
	{
		int intrest =  ((Scrollbar)evt.target).getValue();
		t.setText(intrest +"%");
		return true;
	}
	return false;
	}
	
	
	
}
