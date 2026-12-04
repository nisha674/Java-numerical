import java.util.Scanner;
public class Reverse1{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int rev = 0;
		while(n != 0){
			int lastDigit = n %10;
			rev = (rev*10)+lastDigit;
			n /=10;
		}
		System.out.println("Reversed number : "+rev);
	}
}