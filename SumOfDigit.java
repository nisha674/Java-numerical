import java.util.Scanner;
public class SumOfDigit{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		while(n != 0){
			int lastDigit = n%10;
			sum = sum+lastDigit;
			n /=10;	
		}
		System.out.println("Sum of digit: "+sum);
		
	}
}