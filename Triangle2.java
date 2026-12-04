import java.util.Scanner;
public class Triangle2{
	public static void main(String args[]){
		System.out.println("Enter three angles");
		Scanner sc = new Scanner(System.in);
		int ag1 = sc.nextInt();
		int ag2 = sc.nextInt();
		int ag3 = sc.nextInt();

		if(ag1 == ag2 && ag1== ag3){
			System.out.println("Equilateral Triangle");
		}else if(ag1 == ag2 || ag2== ag3 || ag1 == ag3){
			System.out.println("Isosceles Triangle");
		}else{
			System.out.println("Scalene");
		}

	}
}