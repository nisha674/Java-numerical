import java.util.Scanner;
public class FirstLastSum{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
	
		int n1 = n;
		int lastDigit = n1%10;
		int firstDigit = 0;
		
		while(n >0){
			int ld = n%10;
			firstDigit = ld;
			n /=10;
		}
		System.out.println("Sum of first and last digit: "+(lastDigit+firstDigit));
		
	}
}