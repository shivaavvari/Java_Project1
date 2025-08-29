package General;
import java.applet.Applet;
import java.awt.Button;
import java.awt.Event;
import java.awt.FlowLayout;
import java.awt.Label;
import java.awt.TextArea;
public class copytext extends Applet{
    TextArea t1,t2;
	Button b;
    Label l;	
	@Override
	public void init() {
   String s = " The brown fox jumped the lazy door,The brown fox jumped the lazy door,The brown fox jumped the lazy door,The brown fox jumped the lazy door,The brown fox jumped the lazy door";
	t1 = new TextArea(25,50);
	t1.setText(s);
	
	t2 = new TextArea(25, 50);
    	
	b = new Button("Copy <<<<<<<<");
	l  = new Label("The copy text");
	setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
	add(t1);
	add(t2);
	add(b);
	add(l);
	}
	@Override
	public boolean action(Event evt, Object what) {
    if (evt.target ==b)
	{
		t2.setText(t1.getSelectedText());
		return false;
	}
		return true;
	}	
}
