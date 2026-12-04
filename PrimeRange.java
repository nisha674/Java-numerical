import java.util.Scanner;
public class PrimeRange{
	public static void main(String args[]){
	
	System.out.println("Enter Number: ");
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();

	int end = 1;

	for(int i = 1; i<=n; i++){
		end = end*10;
	}
	
	int start = end/10;

	
	for(int i = start; i <= end-1; i++){
		boolean isPrime = true;
		for(int j = 2; j<=i/2; j++){
			if(i%j == 0){
				isPrime = false;
				break;
			}
		}
		if(isPrime){
		System.out.println(i);
	        }		
	}
		
		
	}
}