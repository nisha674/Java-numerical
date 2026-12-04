import java.util.Scanner;
public class DuckNumber{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

	                while(n !=0){
			int lastDigit = n%10;
			if(lastDigit == 0){
				System.out.println("Duck number");
				return;
			}
			
			n = n/10;     
		}
		System.out.println("not duck number");
	}
}