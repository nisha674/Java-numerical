import java.util.Scanner;
public class NeonNumber{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sq = n*n;
		int sum = 0;
		while(sq >0){
			int lastDigit = sq%10;
			sum +=lastDigit;
			sq /=10;
		}
		if(n == sum){
			System.out.println("Neon Number");
		}else{
			System.out.println("Not Neon Number");
		}
	}
}