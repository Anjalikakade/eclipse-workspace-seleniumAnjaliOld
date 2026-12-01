package Arrays;

public class ArrayUpperCasefirstLetterReverseOtherletter {

	public static void main(String[] args) 
	{
		String array[]= {"abc","nmb","mkl","unm"};
		//output Acb,Nbm ,Mlk,Umn
		String[] output = new String[array.length];  // create array to store output and initialize array size as original array
		
		for(int i=0;i<array.length;i++)
		{
			output[i]=covertReverse(array[i]);
		}
		for(String o:output)
		{
			
			System.out.println(o);
		}

	}
	
	public static String covertReverse(String input)
	{
		StringBuffer buffer = new StringBuffer(input.substring(1));   // buffer=bc
		String rev=buffer.reverse().toString();  // rev=cb
		return input.substring(0, 1).toUpperCase() + rev ;  //Acb
	}

}
