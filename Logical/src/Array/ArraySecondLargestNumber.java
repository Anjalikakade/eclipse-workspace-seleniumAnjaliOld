package Array;

public class ArraySecondLargestNumber {

	public static void main(String[] args) 
	{
		int[] a = {20,10,40,34,77,55};
		int high=a[0];
		int shigh =0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>high)
			{
				shigh=high;
				high =a[i];
			}else if(a[i] > shigh && a[i]!=high)
			{
				shigh=a[i];
			}
		}
		System.out.println("Second Highest No: " +shigh);

	}

}
