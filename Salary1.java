import java.util.Scanner;
public class Salary1{
	public static void main(String args[]){
		System.out.println("Enter Salary and Tax rate");
		Scanner sc = new Scanner(System.in);
		int sal = sc.nextInt();
		int tRate = sc.nextInt();

		int per = (sal*tRate)/100;
		
		System.out.println("Salary after tax: "+(sal-per));
		
		
	}
} 