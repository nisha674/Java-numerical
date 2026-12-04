import java.util.Scanner;
public class Rev{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc =  new Scanner(System.in);
		int num = sc.nextInt();
		
		int rev = 0;
		while(num!=0){
			int lastDigit = num%10;
			rev = (rev*10)+lastDigit;
			num /=10;
		}
		System.out.println(rev);
	}
}