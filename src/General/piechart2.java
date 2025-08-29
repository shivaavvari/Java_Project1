package General;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Paint;

public class piechart2   extends Applet {
	public final int data[] = {20,30,40,10};
	public final String datalabel[] = {"apples","oranges","Mango","banana"};
	public final Color datacolor[] = {Color.red,Color.green,Color.blue, Color.yellow};
	
	int graphoffset = 20;
	int graphdia =120;
	
	
	
	@Override
	public void paint(Graphics g) {
	
	int subtotal =0;
	int startangle =0;
	int piesize;
	
	
	for (int i = 0; i < datalabel.length; i++) {
		
		subtotal  = subtotal + data[i];
        piesize =  subtotal *360 /100  - startangle;
        g.setColor(datacolor[i]);
        g.fillArc(graphoffset, graphoffset,graphdia,graphdia, startangle, piesize);
        startangle = startangle + piesize;
        
        g.drawRect(graphoffset+graphdia+10, graphoffset+i*20, 15, 15);
        g.setColor(datacolor[i]);
        
        g.drawString(datalabel[i],graphoffset+graphdia+10+20 , graphoffset+i*20+15);
        
        
        
		
		
	}
	
	
	
	}
}
