public class Percentage{
	public static void main(String args[]){
		int math = Integer.parseInt(args[0]);
		int phy = Integer.parseInt(args[1]);
		int che = Integer.parseInt(args[2]);
		int bio = Integer.parseInt(args[3]);
		int eng = Integer.parseInt(args[4]);
		
		int total = math+phy+che+bio+eng;
		
		int percentage = total/5;
		System.out.println("Total: "+total);
		System.out.println("Percentage: "+percentage);
	}
}