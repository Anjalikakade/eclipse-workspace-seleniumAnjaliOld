package Arrays;

import java.util.Arrays;

import java.util.Collections;

public class SortingArray
{

	public static void main(String[] args)
	{
		Integer arr1[]= {16,3,5,1,20,7,88,66};
		//Array is ascending order
		Arrays.sort(arr1);
		System.out.println("Sorting array is:" + Arrays.toString(arr1));
		
		//Array in descending order
		Arrays.sort(arr1, Collections.reverseOrder());
		System.out.println("Sorting array is:" + Arrays.toString(arr1));
	}

}
