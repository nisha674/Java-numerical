public class Hour{
	public static void main(String args[]){
		int second = Integer.parseInt(args[0]);
		
		int hour = second/3600;
		
		int min = second%3600;
		int minute = min/60;
                
		int sec = min%60;
		
		System.out.println("Hour: "+hour);
		System.out.println("Minute: "+minute);
		System.out.println("Second: "+sec);
	}
}