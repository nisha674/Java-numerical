import java.util.Scanner;
public class Triangle1{
	public static void main(String args[]){
		System.out.println("Enter Three Angles");

		Scanner sc = new Scanner(System.in);
				int angle1 = sc.nextInt();
		int angle2 = sc.nextInt();
		int angle3 = sc.nextInt();

		String res = ((angle1+angle2+angle3)== 180)?"Valid triangle":"Not valid triangle";
		
		System.out.println(res);
	}
}