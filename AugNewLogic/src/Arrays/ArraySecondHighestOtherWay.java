package Arrays;

public class ArraySecondHighestOtherWay {

	public static void main(String[] args)
	{
		int[] a= {8,9,6,3,25};
		//output secondHighest num 9
		int fhigh =a[0];
		int secondHigh =0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>fhigh)
			{
				secondHigh = fhigh;
				fhigh =a[i];
				
			}else if(a[i]>secondHigh)
			{
				secondHigh=a[i];
			}
		}
		System.out.println("Fist Highest num:" + fhigh);
		System.out.println("Second Highest num:" + secondHigh);

	}

}
