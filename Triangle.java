//import java.lang.Math;
public class Triangle{
	public static void main(String args[]){
		float side = Float.parseFloat(args[0]);
		
		double area = (Math.sqrt(3)/4)*(side*side);
		System.out.println("Area of equilateral Triangle: "+area);
		
	}
}