import java.util.*;
class BallonWeight
{
	public static void main(String[] args) {
		int[]weight={100,30,10,20,50};
		int maxWeight=90;
		System.out.println(maxPerson(weight,maxWeight));
	}
	public static int maxPerson(int[]weight,int maxWeight)
	{
		Arrays.sort(weight);
		int count=0;
		int total=0;
		for (int i=0;i<weight.length;i++) 
		{
			if (total+weight[i]<=maxWeight) 
			{
				total=total+weight[i];
				count++;

			}
		}
		return count;

	}
}