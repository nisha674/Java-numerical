import java.util.Scanner;
public class SumD{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int sum = 0;
		while(num !=0){
			int lastDigit = num%10;
			sum= sum+lastDigit;
			num /=10;
		}
		System.out.println(sum);
	}
}