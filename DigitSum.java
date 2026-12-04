import java.util.Scanner;;
public class DigitSum{
	public static void main(String args[]){
		System.out.println("Eenter Number:  ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int sum = 0;
		while(n >0){
			int lastDigit = n%10;
			sum +=lastDigit;
			n /=10;
		}
		System.out.println("Addition: "+sum);
	}
}