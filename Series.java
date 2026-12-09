import java.util.Scanner;
public class Series{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");

		int n = sc.nextInt();
		
		int count = 0;

		int i = 1;
		int j = 2;
		while(n != count){
			System.out.print(i*j+"  ");
			i++;
			j++;
			count++;
		}
	}
}