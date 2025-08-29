package general2;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Label;
import java.awt.LayoutManager;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;






public  class TabbedPanel extends JPanel{
	

	
String tabs[]= {"one","two","three"};
JTabbedPane jtm = new JTabbedPane();
public TabbedPanel() {

   setLayout(new BorderLayout());
	for (int i = 0; i < tabs.length; i++) {

    jtm.addTab(tabs[i], null,  createPane(tabs[i]));
    jtm.setSelectedIndex(0);
    add(jtm, BorderLayout.CENTER);
	
}
	
}
 JPanel     createPane(String s) {
	// TODO Auto-generated method stub
	JPanel panel = new JPanel();
	panel.add(new JLabel(s));
	 return panel;
}

public static void main(String[] args) {
	
	JFrame j = new JFrame("Tabbed Panel ");
	j.addWindowListener(new WindowAdapter() {
		@Override
		public void windowClosing(WindowEvent e) {
		
	    System.exit(0);
		
		}
	});
	
	j.getContentPane().add( new TabbedPanel(), BorderLayout.CENTER);
	j.setSize(400, 125);
	j.setVisible(true);
	
	
	
}

}