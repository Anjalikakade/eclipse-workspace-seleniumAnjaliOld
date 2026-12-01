package AllStringRelate;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateCharacterfromstring 
{
	public static String removeDublicatechar(String str)
	{
		//traverse string and then intp hashset
		//convert into arrya
		Set<Character> set = new LinkedHashSet<>();
		StringBuffer result = new StringBuffer();
		
		for(char eachletter:str.toCharArray())
		{
			set.add(eachletter);
			
		}
		for(char ch:set)
		{
			result.append(ch);
		}
		return result.toString();
	}

	public static void main(String[] args) 
	{
		String str = "kmhnbggggddd";
		
		String NewString =removeDublicatechar(str);
		System.out.println("Original String :" +str +" " + " New String:" +NewString);
	}

}
