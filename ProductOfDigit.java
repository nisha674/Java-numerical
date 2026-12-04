import java.util.Scanner;
public class ProductOfDigit{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n =sc.nextInt();
		int product = 1;
		while(n!= 0){
		    int lastDigit = n%10;
		    product *=lastDigit;
		    n /=10;
				
		}
		System.out.println("Product of digits: "+product);
		
	}
}