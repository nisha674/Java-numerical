import java.util.Scanner;
public class Division{
	public static void main(String args[]){
	    Scanner sc = new Scanner(System.in);
            System.out.println("Enter Divident: ");
	    int divident = sc.nextInt();
	    System.out.println("Enter Divisor");
	    int divisor = sc.nextInt();
	    
	    int quotient = divident/divisor;
	    int remainder = divident/10;

	    System.out.println("Quitient: "+quotient+"   Remainder: "+remainder);
	    
	}
}