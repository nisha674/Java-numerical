import java.util.Scanner;
public class KaprekarNumber{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();

		int temp = n*n;

		int count = 0;

		while(temp != 0){
			temp /=10;
			count++;
		}

		temp  = n*n;

		if(count %2 == 0){
			int power = 1;

			for(int i = 1; i<=count/2; i++){
				power *=10;
			}

			int firstHalf = temp%power;
			int secondHalf= temp/power;

			int res = firstHalf+secondHalf;

			if(n == res){
				System.out.println("Kaprekar Number");
			}else{
				System.out.println("Not karprekar Number");
			}
		}else{
			System.out.println("Not karpekar number");
		}
		
	}
}