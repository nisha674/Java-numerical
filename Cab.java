import java.util.Scanner;
public class Cab{
	public static void main(String args[]){
		
		System.out.println("Enter Cab rates");
		Scanner sc = new Scanner(System.in);

		int fCab = sc.nextInt();
		int sCab = sc.nextInt();

		if(fCab > sCab){
			System.out.println("Second Cab");
		}else if(sCab > fCab){
			System.out.println("First Cab");
		}else{
			System.out.println("Any");
		}


	}
}