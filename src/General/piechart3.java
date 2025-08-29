package General;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class piechart3 extends Applet{

	public final int data[] = {20,30,40,10};
	public final String datalabel[] = {"apples","oranges","Mango","banana"};
	public final Color datacolor[] = {Color.red,Color.green,Color.blue, Color.yellow};
	
	int graphoffset = 20;
	int graphdia =120;
	
	
	@Override
	public void paint(Graphics g) {

		int startangle = 0;
		int piesize ;
		int subtotal = 0 ;
		
		for ( int i=0;  i< datalabel.length;i++)
		{
			subtotal = subtotal + data[i];
			piesize = subtotal *360 /100- startangle;
		    g.setColor(datacolor[i]);
		   	g.fillArc(graphoffset, graphoffset, graphdia, graphdia, startangle, piesize);
		   startangle += piesize;
		   
		  g.drawRect(graphdia+graphoffset+10, graphoffset +i*20, 15, 15);
		  g.setColor(Color.black);
		  
		  g.drawString(datalabel[i], graphdia+graphoffset+10+20, graphoffset +i*20+15);
		}
		
		
		
		
		
		
	}
	
	
}
