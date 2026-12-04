import java.util.Scanner;
public class Divisible{
	public static void main(String args[]){
		int n1 = 5;
		int n2 = 11;
		
		System.out.println("Enter number to check");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();

		if(num%n1 == 0 && num%n2 ==0){
			System.out.println("Divisible by both");
		}else{
			System.out.println("not divisible by both");
		}
	}
}