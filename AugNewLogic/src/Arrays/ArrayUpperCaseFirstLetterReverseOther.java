package Arrays;
import java.util.*;
public class ArrayUpperCaseFirstLetterReverseOther {

	public static void main(String[] args) 
	{
		String array[]= {"anjali","nmbb","mklk","unm"};
		//output Acb,Nbm ,Mlk,Umn
		String output[]=new String[array.length];
		for(int i=0;i<array.length;i++)
		{
			output[i]=reverse(array[i]);
		}
		//print Array
		System.out.println(Arrays.toString(output));

	}
	public static String reverse(String str)
	{
		String f=str.substring(0,1).toUpperCase();
		String rev=new StringBuffer(str.substring(1)).reverse().toString();
		return f+rev;
	}
 
}
