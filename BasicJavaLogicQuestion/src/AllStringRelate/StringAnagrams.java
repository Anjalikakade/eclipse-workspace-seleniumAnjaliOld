package AllStringRelate;

import java.util.Arrays;

public class StringAnagrams {

	public static void main(String[] args) 
	{
		//anagrams meaning same string lenth with same character but character position will be different
		//str 1 =listen str 2=silent //if u made word with and charcher should be same in bot the string
		String str ="listen";
		String str2 ="silent";
		boolean result=checkAnagrams(str,str2);
		if(result)
		{
			System.out.println("Strings::"+str+" "+"&"+" "+ str2+" " + "are Anagrams");
		}
		else
			System.out.println("Not Anagrams");
	}
	public static boolean checkAnagrams(String str1,String str2)
	{
		if(str1.length() != str2.length())
		{
			return false;
		}
		//convert string into array
		char[] array1=str1.toCharArray();
		char[] array2=str2.toCharArray();
		//sort array
		Arrays.sort(array1);
		Arrays.sort(array2);
		
		return Arrays.equals(array1, array2);
		
		
	}

}
