import java.util.Scanner;
public class FirstAndLast{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int n1 = n;
		int fd = 0;
		 int lastDigit = n1%10;
		while(n > 0){
		   int ld = n%10;
		   fd = ld;
		   n /=10;
		}
		System.out.println("First Digit: "+fd);
		System.out.println("Last Digit: "+lastDigit);
		
	}
}