import java.util.Scanner;
public class Min{
	public static void main(String args[]){
		System.out.println("Enter two values to check");
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		if(n1 < n2){
			System.out.println("Minimum number: "+n1);
		}else if(n2 <n1){
			System.out.println("Minimum number: "+n2);
		}else{
			System.out.println("Both are equal");
		}
	}
}