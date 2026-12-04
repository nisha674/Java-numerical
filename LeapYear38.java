import java.util.Scanner;
public class LeapYear38{
	public static void main(String args[]){
		System.out.println("Enter year: ");
		Scanner sc = new Scanner(System.in);
		int year = sc.nextInt();
		if(year%4 == 0){
			if(year%100 == 0){
				if(year%400 == 0){
					System.out.println("Leap year ");
				}
			}
			System.out.println("Leap Year");
		}else{
			System.out.println("Not leap year");
		}
		
		
	}
}
