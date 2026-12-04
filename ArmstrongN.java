import java.util.Scanner;
public class ArmstrongN{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();

		int num = 1;
		int count = 0;

		while(n != count){
			int temp = num;
			int c1 = 0;
			while(temp !=0){
				temp /=10;
				c1++;	
			}
			temp = num;
			int sum = 0;
			while(temp != 0){
				int lastDigit = temp%10;
				int pow = 1;
				for(int i = 1; i<=c1; i++){
					pow *=lastDigit;
				}
				sum = sum+pow;
			temp /= 10;
			}
			
			if(sum == num){
				System.out.println(num);
				count++;
			}
		num++;
		}
	}
}