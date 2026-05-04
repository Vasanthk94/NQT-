// import java.lang.*;
class Signal
{ 
	//simple logic using array
	// public static void main(String[] args) {
	// 	int time[]={30,25,5};
	// 	String[]signal={"red","green","yellow"};
	//     test(time,signal);
	// }
	// public static void test(int []time,String[]signal)
	// {
	// 	for (int i=0;i<signal.length ;i++) 
	// 	{
	// 		System.out.println(signal[i]+" - "+time[i]+" sec");
			
	// 	}
	// }


//i am using interrupted exception instead of using try catch block because multithread execution if one thread is executing other thread will interupted so i  throw interrupted exception
	 public static void main(String[] args) throws InterruptedException
	 {
	 	int n=10;
	 	runSignal(n);
	 }
	 public static void runSignal(int n) throws InterruptedException
	 {
	 	for (int i=0;i<=n ;i++) 
	 	{
	 		System.out.println("Cycle "+ i);

	 		System.out.println("Red");
	 		Thread.sleep(3000);
	 		System.out.println("Green");
	 		Thread.sleep(2000);
	 		System.out.println("Yellow");
	 		Thread.sleep(1000);
	 		
	 	}
	 }
}