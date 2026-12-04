import java.util.Scanner;
public class HarshedNumber{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n =  sc.nextInt();

		int temp = n;
		int sum = 0;
		
		while(temp !=0){
			int lastDigit = temp%10;
			sum += lastDigit;
			temp /= 10;
		}

		if(n % sum == 0){
			System.out.println("Harshed number");
		}else{
			System.out.println("Not harshed number");
		}
		
	}
}