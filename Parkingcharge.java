class Parkingcharge
{
	public static void main(String[] args) {
		int time=6;
		System.out.println(test(time));
	}
	public static int test(int time)
	{
		int charge=0;
		if(time<=2)
			charge=200;
		else if(time<=5)
			charge=200+(time-2)*50;
		else
			charge=200+(3*50)+(time-5)*20;
		return charge;
	}
}