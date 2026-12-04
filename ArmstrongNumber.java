import java.util.Scanner;
public class ArmstrongNumber{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		int temp = num;
		int count = 0;
		while(temp !=0){
			int ld = temp%10;
			temp  /=10;
			count++;
		}
		System.out.println("Count : "+count);
		
		temp = num;
		int sum = 0;
		while(temp !=0){
			int lastDigit = temp%10;
			int power = 1;
			for(int i = 1; i <= count; i++){
				power = power*lastDigit;
			}			

			sum = sum+power;

		temp /=10;	
		}

		if(num == sum){
			System.out.println("Armstrong number");
		}else{
			System.out.println("Not armstrong number");
		}		
}
		
			
}