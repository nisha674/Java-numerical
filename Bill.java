import java.util.Scanner;
public class Bill{
	public static void main(String args[]){
		System.out.println("Majors and Tution fees");
		System.out.println("1.Science\n 2.Arts\n 3.Commerse\n");
		
		Scanner sc = new Scanner(System.in);
		int major = sc.nextInt();

		switch(major){
			case 1:
			System.out.println("You have selected Science");
			System.out.println("1.Physics\n 2.Chemistry\n 3.Biology");
			int ch1 = sc.nextInt();
			switch(ch1){
				case 1:
				System.out.println("You have selected commerse -> Physics");
				System.out.println("Your course fees is "+ 500);
				break;
				case 2:
				System.out.println("You have selected commerse -> Chemistry");
				System.out.println("Your course fees is "+450);
				break;
				case 3:
				System.out.println("You have selected commerse -> Biology");
				System.out.println("Your course fees is "+400);
				break;
				default:
			System.out.println("Invalid Input");



			}
			break;
			case 2:{
			System.out.println("You have selected  Arts");
			System.out.println("1.Literature \n 2.History\n 3.Psychology");
			int ch2 = sc.nextInt();
			switch(ch2){
				case 1:
				System.out.println("You have selected arts -> Literature");
				System.out.println("Your course fees is "+ 300);
				break;
				case 2:
				System.out.println("You have selected arts -> History");
				System.out.println("Your course fees is "+350);
				break;
				case 3:
				System.out.println("You have selected arts -> Psychology");
				System.out.println("Your course fees is "+400);
				break;
				default:
			System.out.println("Invalid Input");



			        }
		        }
			break;
			case 3:{
			System.out.println("You have selected  Commerse");
			System.out.println("1.Economics \n 2.Accounting\n 3.Business studies");
			int ch3 = sc.nextInt();
			switch(ch3){
				case 1:
				System.out.println("You have selected Commerse -> Economics");
				System.out.println("Your course fees is "+ 300);
				break;
				case 2:
				System.out.println("You have selected Commerse -> Accounting");
				System.out.println("Your course fees is "+350);
				break;
				case 3:
				System.out.println("You have selected Commerse -> Business        studies");
				System.out.println("Your course fees is "+400);
				break;
				default:
			        System.out.println("Invalid Input");



			        }
		        }
			break;
			default:
			System.out.println("Invalid Input");

		}
	}
}