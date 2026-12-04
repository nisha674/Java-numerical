class SimpleInterest{
	public static void main(String[] args){
		int principle = Integer.parseInt(args[0]);
		int rate = Integer.parseInt(args[1]);
		int time = Integer.parseInt(args[2]);

		int simpleInterest = (principle*rate*time)/100;
		System.out.println("Simple Interest: "+simpleInterest);
	}
}