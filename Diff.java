import java.util.Scanner;
public class Diff{
	public static void main(String args[]){
		System.out.println("Enter two values");
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();

		int diff = n1-n2;
		String res = (diff >10)?"Difference is greater than 10":"Difference is less than 10";
		System.out.println(res);
		
	}
}