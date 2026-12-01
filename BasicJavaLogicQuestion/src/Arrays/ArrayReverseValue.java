package Arrays;

public class ArrayReverseValue {

	public static void main(String[] args) 
	{
		String[] array = {"abc", "nbm","kmo","lkh"};
		//output cba,mbn,omk,hkl
		String output[]= new String[array.length];
		
		for(int i=0;i<array.length;i++)
		{
			output[i]=reverseToUpperCase(array[i]);
		}
		
		// to print output array
		for(String o: output)
		{
			System.out.println(o);
		}

	}
	
	//to reverse and convert into uppercase
	public static String reverseToUpperCase(String input)
	{
		
		String buffer = new StringBuffer(input).reverse().toString();  // cba
		
		String f=buffer.substring(0, 1).toUpperCase();
		String other =buffer.substring(1);
		return f + other;    //Cba
		//return buffer.toUpperCase();
	}

}
