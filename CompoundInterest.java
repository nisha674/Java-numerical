public class Compound{
	public static void main(String args[]){
		int principle = Integer.parseInt(args[0]);
		int rate = Integer.parseInt(args[1]);
		int time = Integer.parseInt(args[3]);

		int cp = principal * (Math.pow((1 + rate / 100), time)) - principal;

		System.out.println("compound interest: "+cp);
        }
}