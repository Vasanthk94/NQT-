import java.util.Arrays;
class Zero
{
	public static void main(String[] args) {
		int[]arr={0,3,0,4,5,8,0,9};
		System.out.println(Arrays.toString(test(arr)));
	}
	public static int[] test(int[]arr)
	{
		int index=0;
		for (int i=0;i<arr.length ;i++ ) 
		{
			if (arr[i]!=0) 
			{
				arr[index++]=arr[i];
			}
		}
		while(index<arr.length)
		{
			arr[index++]=0;
		}
		return arr;
	}
}