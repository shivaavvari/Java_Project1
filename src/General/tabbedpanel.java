package General;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Panel;
import java.awt.event.WindowAdapter;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class tabbedpanel extends JPanel{

	String tabs[] = {"One","two","three","Four"}; // Number of tabs we wish to have 
	public JTabbedPane  tabbedPane = new JTabbedPane();// we are creating a tabbedpane to add individual tabs.
    public tabbedpanel() // Constructor of main class tabbed panel 
    {
    	setLayout(new BorderLayout()); // create layout  
    	
    	for (int i = 0; i < tabs.length; i++) {     // iterate over tabs[]
		
    		tabbedPane.addTab(tabs[i], null, createPane(tabs[i])); //  add each tab to tabpane , icon ..function to create createPane
    		tabbedPane.setSelectedIndex(0); //  set index ;
    		add(tabbedPane,BorderLayout.CENTER); // add tabbedpane to jpanel 
		}
    	
    }
	JPanel createPane(String s) {
		JPanel p =  new JPanel(); //
		p.add(new JLabel(s));
		return p;
	}
	
	public static void main(String[] args) {
		JFrame frame = new JFrame("Tabbed Pane Example");
		frame.addWindowListener(new WindowAdapter() {
			public void windowClosing(java.awt.event.WindowEvent e) {
				System.exit(0);
						}
			} );
		
		frame.getContentPane().add(new tabbedpanel(),BorderLayout.CENTER);
		frame.setSize(400,125);
		frame.setVisible(true);
		
	}
	
}
