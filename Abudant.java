import java.util.Scanner;
public class Abudant{
	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number: ");
		int n = sc.nextInt();

		for(int i = 2; i<=n; i++){
			int sum = 0;
			for(int j = 2; j <=i/2; j++){
				if(i%j == 0){
					sum = sum+j;
				}
			}

			if(sum > i){
				System.out.println(i);
			}
		}
		
	}
}