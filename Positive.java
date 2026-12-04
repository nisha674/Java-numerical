import java.util.Scanner;
public class Positive{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		if(n >0){
			System.out.println("Positive");
		}else if(n <0){
			System.out.println("Negative");
		}
		else{
			System.out.println("Zero");
		}
	}
}