package Arrays;

public class ArrayLargestElement {

	public static void main(String[] args) 
	{
		int[] array = {2,7,9,3,15,78};
		//output max = 15
		int max=array[0];
		for(int num : array)
		{
			if(num>max)
			{
				max=num;
			}
		}
		System.out.println("Maximun Number in the array is:" + max);

	}

}
