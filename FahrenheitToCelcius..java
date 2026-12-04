public class FahrenheitToCelcius{
	public static void main(String args[]){
		int c = Integer.parseInt(args[0]);
		float f = (c*9/5)+32;
		System.out.println("Fahrenheit to  celcius: "+f);
	}
}