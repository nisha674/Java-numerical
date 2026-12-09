import java.util.Scanner;
public class PerfectSquare{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();

		int count = 0;
		int temp = n;
		while(count != n){
			System.out.print(temp*temp+" ");
			count++;
			temp--;
		}
		
	}
}