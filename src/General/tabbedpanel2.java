

package General;



import java.awt.BorderLayout;
import java.awt.LayoutManager;
import java.awt.event.WindowAdapter;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

 class tabbedpan2 extends JPanel{
    @Override
    public void setLayout(LayoutManager mgr) {
    	// TODO Auto-generated method stub
    	super.setLayout(new BorderLayout());
    }
	String tabs[] = {"one","two","three","four"};
	JTabbedPane jTabbedPane = new JTabbedPane();
	
   public tabbedpan2() {
   for (int i = 0; i < tabs.length; i++) {
 jTabbedPane.addTab(tabs[i], null, checkpanel(tabs[i]));
 jTabbedPane.setSelectedIndex(0);
 add(jTabbedPane,BorderLayout.CENTER);
}
	   
	   
	   
	   
	   
}

JPanel checkpanel(String s) {
	// TODO Auto-generated method stub
JPanel j= new JPanel();
 j.add(new JLabel());

return j;
}
 }

public class tabbedpanel2 {
public static void main(String[] args) {
	
	JFrame frame = new JFrame();
	frame.addWindowListener(  new  WindowAdapter() {
	  
     public void windowClosing(java.awt.event.WindowEvent e) {
    	 
    	 System.exit(0);
    	 
     }; 
	
	}    );
	
	frame.getContentPane().add(new tabbedpan2(), BorderLayout.CENTER);
	frame.show();
}

}



