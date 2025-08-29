package General;

public class ifelse {

  public static void main(String[] args) {
	  int a =325, b= 712,c = 478;
	  System.out.println("Largest value is:");
	  if(a>b)
		  if (a>c)
			   System.out.println(" A is greatest: ");
		  else {
			System.out.println("C is greatest :");
		}
	  else {
		if (b>c)
			System.out.println("B is greatest");
		else {
			System.out.println("C is greatest");
		}
	}	   
	  
}
	
}
