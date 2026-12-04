import java.util.Scanner;
public class SwapDigit{
	public static void main(String args[]){
		System.out.println("Enter number: ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();

		int last = num%10;
		int first = 0;
		int temp = num;
		int count = 0;
		
		while(temp != 0){
			first = temp%10;
			temp /=10;
			count++;
		}

		int divisor = 1;

		for(int i = 1 ; i< count; i++){
			divisor = divisor*10;
		}

		int middle = (num % divisor)/10;

		int result = last*divisor+middle*10+first;

		System.out.println(result);
	}
}