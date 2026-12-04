import java.util.Scanner;
public class Marks{
	public static void main(String args[]){
		System.out.println("Enter marks");
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();

		String res = (m >= 90)?"Excellent":(m >=75)?"Good":(m>=50)?"Average":"Poor";
		System.out.println(res);
	}
}