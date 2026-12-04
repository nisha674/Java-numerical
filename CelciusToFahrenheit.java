public class CelciusToFahrenheit{
	public static void main(String args[]){
		float f = Float.parseFloat(args[0]);
		float c = (f-32)*5/9;
		System.out.println("Celcius to Fahrenheit: "+c);
	}
}