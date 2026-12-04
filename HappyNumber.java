import java.util.Scanner;
public class HappyNumber{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();

		while(num != 1 && num !=4){
			int sum = 0;
			while(num !=0){
				int lastDigit = num%10;
				sum = sum+(lastDigit*lastDigit);
				num /=10;
			}
			num = sum;
		}

		if(num == 1){
			System.out.println("Happy Number");
		}else{
			System.out.println("Not Happy Number");
		}		
		

	}
}