package Arrays;
import java.util.*;

public class ArraySecondHighestNumber {

	public static void main(String[] args) 
	{

		int[] a= {8,9,6,3,25};
		int temp=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[j]<a[i])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));
		int s=a.length;
		System.out.println("Second Highest Number:" +a[s-2]);

	}

}
