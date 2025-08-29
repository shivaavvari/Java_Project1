package General;

public class Switches {
public static void main(String[] args) {
	

	int mth=4;
String season;
switch(mth)
{
case 12:
case 1:
case 2:
	season = "winter";
case 3:
case 4:
	season = "Spring";
	break;
	
case 8:
	season ="summer";
	break;
	
default:
	season ="invalid month";
}
	System.out.println("April is the season"+season+".");


}
}