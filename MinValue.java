import java.util.Scanner;
public class MinValue{
	public static void main(String args[]){
		System.out.println("Enter three values");
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int n3 = sc.nextInt();
		
		int total = n1+n2+n3;	

		int max = (n1>n2 && n1 >n3)?n1:(n2>n1 && n2 > n3)?n2:n3;
		int min = (n1 <n2 && n1 < n3)?n1:(n2<n1 && n2 < n3)?n2:n3;

		int med = total-(max+min);
		System.out.println("Middle value is: "+med);		

		}
}