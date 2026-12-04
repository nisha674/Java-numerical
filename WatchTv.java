import java.util.Scanner;
public class WatchTv{
	public static void main(String args[]){
		System.out.println("Enter two values");
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();

		String res = (n1>n2)? "Steps: "+(n1-n2):"Steps: "+(n2-n1);
		System.out.println(res);

		
	}
}