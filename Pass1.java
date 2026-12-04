import java.util.Scanner;
public class Pass1{
	public static void main(String args[]){
		System.out.println("Enter Student marks: ");
		Scanner sc = new Scanner(System.in);
		int marks = sc.nextInt();
		if(marks > 40){
			System.out.println("PASS");
		}else{
			System.out.println("FAIL");
		}
	}
}