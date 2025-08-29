package General;

import java.applet.Applet;
import java.awt.Event;
import java.awt.Label;
import java.awt.Scrollbar;
import java.awt.TextField;

public class scroll extends Applet{
	
Scrollbar sb = new  Scrollbar(Scrollbar.HORIZONTAL, 1, 0, 50, 100);
Label l = new Label("Choose your tax rate");
TextField t = new TextField("50% ",3);

@Override
	public void init() {
		// TODO Auto-generated method stub
	add(sb);
	add(l);
	add(t);
	
	}

@Override
	public boolean handleEvent(Event evt) {
		// TODO Auto-generated method stub
	if (evt.target instanceof Scrollbar)
	{ int taxrate = ((Scrollbar)evt.target).getValue();
	 t.setText(taxrate+"%");
	return true;}
	else return false;
	
	}
	
	
	
	
}



