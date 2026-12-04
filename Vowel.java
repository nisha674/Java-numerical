import java.util.Scanner;
public class Vowel{
	public static void main(String args[]){
		System.out.println("Enter Character");
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		
		char up = Character.toUpperCase(ch);

		if(up == 'A' || up == 'E' || up == 'I' || up == 'O' || up == 'U'){
			System.out.println("VOWEL");
		}else{
			System.out.println("CONSONANT");
		}
	}
}