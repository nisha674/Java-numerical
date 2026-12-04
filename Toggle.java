import java.util.Scanner;
public class Toggle{
	public static void main(String args[]){
		System.out.println("Enter Alphabet");
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		
		if(ch >= 'a' && ch <= 'z'){
		 	int n = (int)ch;
			System.out.println((char)(n-32));
		}else{
			int n = (int)ch;
			System.out.println((char)(n+32));
		}		
	}
}