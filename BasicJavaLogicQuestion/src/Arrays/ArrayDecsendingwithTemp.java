package Arrays;

public class ArrayDecsendingwithTemp {

	public static void main(String[] args) 
	{
		int[] arr1= {8,9,6,3,25};
		
		int temp=0;
		
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=i+1;j<arr1.length;j++)
			{
				if(arr1[j]>arr1[i])     //for assending just change if condition a[j]<a[i]
				{
					temp=arr1[i];
					arr1[i]=arr1[j];
					arr1[j] =temp;
				}
			}
		}
		//print array
		for(int i=0;i<arr1.length;i++)
		{
			System.out.print(arr1[i] + " ");
		}

	}

}
