import java.util.Scanner;
public class Digits{
	public static void main(String args[]){
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
	
		String empty = "";

		while(n !=0){
			int lastDigit = n%10;
			switch(lastDigit){
				case 1:
				empty = "One "+empty;
				break;
				case 2:
				empty = "Two "+empty;
				break;
				case 3:
				empty = "Three "+empty;
				break;
				case 4:
				empty = "Four "+empty;
				break;
				case 5:
				empty = "Five "+empty;
				break;
				case 6:
				empty = "Six "+empty;
				break;
				case 7:
				empty = "Seven "+empty;
				break;
				case 8:
				empty = "Eight "+empty;
				break;
				case 9:
				empty = "Nine "+empty;
				break;	
			}
			n /=10;
		}
		System.out.println(empty);
		

		
	}
}