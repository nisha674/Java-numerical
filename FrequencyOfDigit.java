import java.util.Scanner;

public class FrequencyOfDigit{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();
		
		for(int i = 0; i <= 9; i++){
			int temp = n;
			int count = 0;
			while(temp != 0){
				int ld = temp%10;
				if(ld == i){
					count++;
				}
				temp /=10;
			}

			if(count >=1){
				System.out.println(i+"  Occures: "+count+"  Times");
			}
		}
	}
}