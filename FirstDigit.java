import java.util.Scanner;
public class FirstDigit{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int last = n%10;
		
		int first = 0;
		
		while(n >0){
			int lastDigit = n%10;
			first = lastDigit;
 			n/=10;
		}
		
		System.out.println("First Digit: "+first);
		System.out.println("Last Digit: "+last);

		int res = (first>last)?first:last;
		
		System.out.println("Larger Digit: "+res);
		
	}
}