public class Solution{
	public static void main(String args[]){
		int a = 5;
		a +=  a++ + ++a + --a;
		System.out.println(a);
	}
}