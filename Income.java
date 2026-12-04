import java.util.Scanner;
public class Income{
	public static void main(String args[]){
		System.out.println("Enter percentage and income");
		Scanner sc = new Scanner(System.in);
		int per = sc.nextInt();
		int income = sc.nextInt();

		String result = (per>=75 && income <= 200000)?"Eligible":"Not eligible";
		System.out.println(result);
		
	}
}