import java.util.Scanner;
public class DuckNth{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();

		int num = 10;
		int count = 0;
		
		while(n != count){
			boolean isDuck = false;
			int temp = num;
			while(temp != 0){
				int lastDigit = temp%10;
				if(lastDigit == 0){
					isDuck = true;
					break;
				}
		   	        temp /=10;
			}
			if(isDuck){
				System.out.println(num);
				count++;
			}
		num++;
		}
	}
}