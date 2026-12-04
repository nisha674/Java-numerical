import java.util.Scanner;
public class OddEven{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();
		String res = (n%2==0)?"EVEN":"ODD";
		System.out.println(res);
	}
}