package Arrays;

import java.util.Arrays;

public class ArrayDescendingWithtemp {

	public static void main(String[] args) 
	{
		int a[]= {3,1,15,9,7,18};
		//18 15 9 7 3 1
		int temp =0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[j]>a[i])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		
		//print array
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i] + " ");
		}
		
		//or
		System.out.println(Arrays.toString(a));
		
	}

}
