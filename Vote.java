import java.util.Scanner;
public class Vote{
	public static void main(String args[]){
		System.out.println("Enter age to check eligibility");
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();

		if(age >=18 && age < 100){
			System.out.println("Eligible for voting");
		}else{
			System.out.println("Not eligible for voting");
		}
	}
}