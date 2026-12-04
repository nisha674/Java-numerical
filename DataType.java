public class DataType{
	public static void main(String args[]){
		int a = Integer.parseInt(args[0]);
		float b = Float.parseFloat(args[1]);
		double c = Double.parseDouble(args[2]);
		char d = args[3].charAt(0);
		boolean e = Boolean.parseBoolean(args[4]); 

		System.out.println("Integer input= "+a);
		System.out.println("Float input= "+b);
		System.out.println("Double input= "+c);
		System.out.println("Character input= "+d);
		System.out.println("Boolean input= "+e);

	}
}