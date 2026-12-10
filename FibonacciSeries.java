import java.util.Scanner;
public class FibonacciSeries{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();

		int a = 0;
		int b = 1;
		int c;

		for(int i = 1; i<=9; i++){
			System.out.print(a+" ");

			c = a+b;
			a = b;
			b = c;
		}
	}
}