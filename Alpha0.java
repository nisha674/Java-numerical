import java.util.Scanner;
public class Alpha0{
	public static void main(String args[]){
		System.out.println("Enter input");
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		
		if((ch >= 'A' && ch <= 'Z')|| (ch >= 'a' && ch <= 'z')){
			System.out.println("Alphabet");
		}else{
			System.out.println("not alphabet");
		}
	}
}