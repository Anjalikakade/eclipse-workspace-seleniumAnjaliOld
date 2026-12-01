package Array;

import java.util.Arrays;

public class StringAnamgaras {

	public static void main(String[] args) 
	{
		String str="silent";
		String str1 ="listen";
		if(find(str,str1))
		{
			System.out.println("Strings are anagrams");
		}
		else 
			System.out.println("Strings are Not anagrams");
	

	}
	public static boolean find(String str,String str1)
	{
		if(str.length() != str1.length())
		{
			return false;
		}
		char c[]=str.toCharArray();
		char c1[] =str1.toCharArray();
		Arrays.sort(c);
		Arrays.sort(c1);
		
		return Arrays.equals(c, c1);
	}

}
