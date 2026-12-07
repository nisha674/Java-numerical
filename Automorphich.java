import java.util.Scanner;
public class Automorphich{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int n = sc.nextInt();

		for(int i = 1; i<=n ; i++){
			int len = 0;
			int temp = i;
			while(temp !=0){
				temp /=10;
				len++;
			}

			int square = i*i;

			int pow = 1;
			for(int j = 1; j<=len; j++){
				pow = pow*10;
			}

			int res = square%pow;
			if(i == res){
				System.out.println(i);
			}
		}
	}
}