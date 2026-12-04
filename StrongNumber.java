import java.util.Scanner;
public class StrongNumber{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int temp = n;
		int sum = 0;
		while(n!= 0){
			int lastDigit = n%10;
			
			int fact = 1;
			for(int i = 1; i<=lastDigit; i++){
				fact = fact*i;
			}
			sum= sum+fact;
			n /=10;
		}
		if(temp == sum){
			System.out.println("Strong number");
		}else{
			System.out.println("Not strong number");
		}
	}
}