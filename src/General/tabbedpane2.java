package General;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Label;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class tabbedpane2  extends JPanel{

	
	 String tabs[] = {"one","two","three","four"};
	 public  JTabbedPane  tabbedPane3 = new JTabbedPane();
	 public tabbedpane2() {
		setLayout(new BorderLayout());	
		for (int i = 0; i < tabs.length; i++) {
	            tabbedPane3.addTab(tabs[i], null,  createPane(tabs[i]));
	            tabbedPane3.setSelectedIndex(0);
	            add(tabbedPane3, BorderLayout.CENTER);
	            }
		}

	JPanel createPane(String s)
	{
	JPanel j = new JPanel();
    j.add(new JLabel(s));
    return j;
    
	}
	
	public static void main(String[] args) {
		JFrame  frame = new JFrame();
		
		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
			 System.exit(0);
			}
		});
		
		
		
		frame.getContentPane().add(new tabbedpane2(), BorderLayout.CENTER);
		frame.setSize(400,125);
		frame.setVisible(true);
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
