import java.util.Scanner;
public class StrongNth{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();

		int num = 1;
		int count = 0;
	
		while(count != n){
			int temp = num;
			int sum = 0;
			while(temp !=0){
				int lastDigit = temp%10;
				int fact = 1;
				for(int i = 1; i<=lastDigit; i++){
					fact = fact*i;
				}
				sum +=fact;
			 temp /=10;
			}
			if(sum == num){
				System.out.println(num);
				count++;
			}
		 num++;
		}

	}
}