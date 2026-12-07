import java.util.Scanner;
public class DigitCompare{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();

		int small = 9;
		int large = 0;

		while(n!= 0){
			int lastDigit = n%10;

			if(lastDigit > large){
				large = lastDigit;
			}else if(lastDigit < small){
				small = lastDigit;
			}

		n/=10;
		}

		System.out.println("Large Digit: "+large);
		System.out.println("Small Digit: "+small
);
		
	
	}
}