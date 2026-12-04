import java.util.Scanner;
public class Max{
	public static void main(String args[]){
		System.out.println("Enter three numbers to compare");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();

		if(a > b && a >c){
			System.out.println("A is large among them: "+a);
		}else if(b > a && b > c){
			System.out.println("B is Large among them: "+b);
		}else if(c >a && c > b){
			System.out.println("C is Large among them: "+c);
		}else{
			System.out.println("All of them are equal");
		}

	}
}