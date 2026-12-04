public class Day{
	public static void main(String args[]){
		int days = Integer.parseInt(args[0]);
		
		int year = days/365;
		int remDay = days%365;
		int month = remDay/30;
		int remMonth = remDay%30;
		int week = remMonth/7;
		System.out.println("Year: "+year);
		System.out.println("Month: "+month);
		System.out.println("Week: "+week);
		System.out.println("Days: "+remMonth);		
	}
}