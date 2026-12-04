import java.util.Scanner;
public class Division35{
	public static void main(String args[]){
		System.out.println("Enter Number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(n%5 ==0 &&n%11 ==0){
			System.out.println("Multiple of both  5 and 11");
		}else{
			System.out.println("Not multiple");
		}
		
	}
}
