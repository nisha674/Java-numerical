import java.util.Scanner;
public class Alpha36{
	public static void main(String args[]){
		System.out.println("Enter Alphabet");
		Scanner sc = new Scanner(System.in);
		char ch  = sc.next().charAt(0);
		
		if((ch >= 'a' && ch <='z')|| ch >='A' && ch <= 'Z'){
			System.out.println("Character");
		}else{
			System.out.println("Not Character");
		}
		
	}
} 