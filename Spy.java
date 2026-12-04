import java.util.Scanner;
public class Spy{
   public static void main(String args[]){
	System.out.println("Enter Number");
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int product = 1;
	int sum =0;
	while(n > 0){
		int lastDigit = n%10;
		product *=lastDigit;
		sum +=lastDigit;
		n /=10;
	}
	if(product == sum){
		System.out.println("Neon");
	}else{
		System.out.println("NO");
	}
 }
}