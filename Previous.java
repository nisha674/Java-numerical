import java.util.Scanner;
public class Previous{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();

		int count = 0;
		
		int i = 3;
		while(count !=n){
		
			System.out.print(i+"  ");
			int res = i*2;
			count++;
			i = res;
		}
	}
}