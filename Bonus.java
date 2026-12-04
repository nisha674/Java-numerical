import java.util.Scanner;
public class Bonus{
	public static void main(String args[]){
		System.out.println("Enter rating: ");
		Scanner sc = new Scanner(System.in);
		int rating = sc.nextInt();
		
		String res = rating > 8?"15% Bonus":rating <=8 && rating >=5?"10% Bonus":"No Bonus";
		System.out.println(res);
		
	}
}