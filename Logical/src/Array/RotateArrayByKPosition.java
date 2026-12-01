package Array;

import java.util.Arrays;

public class RotateArrayByKPosition {

	public static void main(String[] args) 
	{
		int a[]= {1,2,3,4,5};
		int k=2;
		//rotate by k=2
		//output [4,5,1,2,3] --rotate by last two element
		int n = a.length;
		int result[] = new int[n];
		//add last two element at first 4,5
		for(int i=0;i<k;i++)
		{
			result[i]=a[n-k+i];
		}
		
		//first element as it is at last 1,2,3
		for(int i=k;i<n;i++)
		{
			result[i]=a[i-k];
		}
		
		//print new array
		System.out.println(Arrays.toString(result));

	}

}
