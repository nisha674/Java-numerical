import java.util.Scanner;
public class DisariumNumber{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();


		int temp = n;
		int rev = 0;
		while(temp != 0){
			int lastDigit = temp%10;
			rev = (rev*10)+lastDigit;
			temp = temp/10;
		}

		int sum = 0;
		int position = 1;
		
		while(rev != 0){
			int lastDigit = rev%10;
			int mul = 1;
			for(int i = 1; i<=position; i++){
				mul = mul*lastDigit;
			}
			sum +=mul;

			rev /=10;
			position++;
		}

		if(n == sum){
			System.out.println("Disarium number");
		}else{
			System.out.println("Not a disarium number");
		}

		
	}
}