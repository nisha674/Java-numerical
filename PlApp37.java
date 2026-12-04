import java.util.Scanner;
public class PlApp37{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter cost price: ");
		int cp = sc.nextInt();
		System.out.println("Enter selling price");
		int sp = sc.nextInt();

		if(sp>cp){
			System.out.println("Profit");
		}else if(cp> sp){
			System.out.println("Loss");
		}else{
			System.out.println("No profit No Loss");
		}

	}
}