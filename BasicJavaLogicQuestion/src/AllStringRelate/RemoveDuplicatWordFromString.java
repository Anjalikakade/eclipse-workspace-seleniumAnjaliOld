package AllStringRelate;


import java.util.*;

public class RemoveDuplicatWordFromString {

	public static void main(String[] args) 
	{
		String str = "Testing is important testing";
		
		String newString =removeWordString(str);
		System.out.println("Original String :" +str);
		System.out.println("New String: " +newString);

	}
	public static String removeWordString(String str)
	{
		String[] words=str.split(" ");
		Set<String> set = new HashSet<String>();
		StringBuilder b = new StringBuilder();
		
		for(String word : words)
		{
			String lowerCase =word.toLowerCase();
			if(!set.contains(lowerCase))
			{
			set.add(lowerCase);
			b.append(lowerCase).append(" ");
			}
		}
		return b.toString();
	}

}
