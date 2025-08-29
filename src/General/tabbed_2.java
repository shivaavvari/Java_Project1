package General;

import java.applet.Applet;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.LayoutManager;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

 class tabbed_2 extends  Applet {
	
@Override
public void setLayout(LayoutManager mgr) {
	// TODO Auto-generated method stub
	super.setLayout(new BorderLayout());
	String tabs[] = {"one","two","three"};
	JTabbedPane  jtp = new JTabbedPane();
	for (int i = 0; i < tabs.length; i++) {
		
	
	
	jtp.addTab(tabs[i], null, checkpanel(tabs[i]));
	jtp.setSelectedIndex(0);
	
}
	
}

JPanel  checkpanel(String s) {
	JPanel panel = new JPanel();
	panel.add(new JLabel());
	
	return panel;
	
	
}
	

}
