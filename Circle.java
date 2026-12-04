public class Circle{
	public static void main(String args[]){
		int r = Integer.parseInt(args[0]);
		float PI = 3.14f;
		float diameter= 2*r;
		float area = PI*r*r;
		float circumference = 2*PI*r;

		System.out.println("Diameter of circle: "+diameter);
		System.out.println("Area of circle: "+area);
		System.out.println("Circumference of circle: "+circumference);
	}
}