package Arrays;

public class ArrayLargestNumber {

	public static void main(String[] args) 
	{
		int a[]= {3,2,15,9,78};
		//output 78
		int max=a[0];
		for(int num :a)
		{
			if(num>max)
			{
				max=num;
			}
		}
		System.out.println("Maximum Number is: " + max);

	}

}
