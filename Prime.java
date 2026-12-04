import java.util.Scanner;
public class Prime{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();

				
		for(int i = 2; i<= num/2; i++){
			if(num %i == 0){
				System.out.println("Not Prime number");
				return;
			}
		}
		System.out.println("Prime Number");



	}
}