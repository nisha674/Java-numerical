import java.util.Scanner;
public class Multiple{
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter number");
	
	int n = sc.nextInt();
	if(n%3==0&& n%5==0){
		System.out.println("Multiple of both 3 & 5");
	}else{
		System.out.println("Not multiple of both ");
	}
		
}
}