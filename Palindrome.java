import java.util.Scanner;
public class Palindrome{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int n1 = n;
		int rev = 0;
		while(n > 0){
			int lastDigit = n%10;
			rev = (rev*10)+lastDigit;
			n /=10;
		}
		if(rev == n1){
			System.out.println("Palindrome Number");
		}else{
			System.out.println("Not Palindrome");
		}
	}
}