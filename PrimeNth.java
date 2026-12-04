import java.util.Scanner;
public class PrimeNth{
	public static void main(String args[]){
		System.out.println("Enter nth term");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int count = 0;
		int num = 2;

		while(n != count){
			boolean isPrime = true;
			for(int i = 2; i<= num/2; i++){
				if(num%i == 0){
					isPrime = false;
					break;
				}
			}
			if(isPrime){
				System.out.println(num);
				count++;
			}
			num++;
		}
			
		
	
		}
}