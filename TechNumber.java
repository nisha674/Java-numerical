import java.util.Scanner;
public class TechNumber{

	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n  = sc.nextInt();

		int temp = n;
		int count = 0;
		while(temp != 0){
			temp /=10;
			count++;
		}

		if(count%2== 0){
			int divisor = 1;
			for(int i = 1; i<=count/2;i++){
				divisor  = divisor*10;
			}
			int firstHalf = n%divisor;
			int secondHalf = n/divisor;

			int sum = firstHalf+secondHalf;
			System.out.println(sum);
			
			int res = sum*sum;

				if(res == n){
				System.out.println("Tech number");
				return;
			        }
		}

		System.out.println("Not Tech number");
		
	}

}