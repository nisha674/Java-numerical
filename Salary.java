import java.util.Scanner;
public class Salary{
	public static void main(String args[]){
		System.out.println("Enter Basic salary , HRA,DA,TAX");
		Scanner sc = new Scanner(System.in);
		int salary = sc.nextInt();
		int hra = sc.nextInt();
		int da = sc.nextInt();
		int tax = sc.nextInt();

		int bHra = (salary*hra)/100;
		int bDa = (salary*da)/100;
		
		int bSalary = bHra+bDa+salary;
		System.out.println(bSalary);

		int per2 = (bSalary*tax)/100;
		int result = bSalary-per2;
		System.out.println(result);

	}
}