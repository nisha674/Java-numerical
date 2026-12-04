public class Meter{
	public static void main(String args[]){
		float centimeter = Float.parseFloat(args[0]);
		float meter = centimeter/100;
		float kilometer = centimeter/100000;
		
		System.out.println("cm to m: "+meter);
		System.out.println("cm to km: "+kilometer);

	}
}