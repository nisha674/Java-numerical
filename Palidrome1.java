import java.util.Scanner;
public class Palindrome1{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int n  = sc.nextInt();
		
		int temp = n;
		int rev = 0;
		while(n != 0){
			int lastDigit = n%10;
			rev = (rev*10)+lastDigit;
			n /=10;
		}
		if(temp == rev){
			System.out.println("Palindrome number");
		}else{
			System.out.println("Not palindrome number");
		}
	}
}