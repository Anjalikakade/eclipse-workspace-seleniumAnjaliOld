package AllStringRelate;

import java.util.*;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindFirstNonRepeatingCharacter {

	public static void main(String[] args) 
	{
		String str="siswss";
		char result = FindNonRepeating(str);
        
        if (result != '\0') {
            System.out.println("The first non-repeated character is: " + result);
        } else {
            System.out.println("No non-repeated character found.");
        }
	}
	public static char FindNonRepeating(String str)
	{
		LinkedHashMap<Character,Integer> map = new LinkedHashMap<Character, Integer>();
		for(char ch:str.toCharArray())
		{
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		for(Map.Entry<Character, Integer> entry:map.entrySet())
		{
			if(entry.getValue()==1)
			{
				return entry.getKey();
			}
		}
		return '0';
	}

}
