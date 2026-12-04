import java.util.Scanner;
public class Equal{
	public static void main(String args[]){
		System.out.println("Enter two numbers");
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		if(n1 == n2){
			System.out.println("Equal Numbers");
		}else{
			System.out.println("Not equal numbers");
		}
	}
}