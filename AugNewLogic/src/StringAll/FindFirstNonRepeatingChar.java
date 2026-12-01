package StringAll;
import java.util.*;
public class FindFirstNonRepeatingChar {

	public static void main(String[] args)
	{
		String str ="anjali";
		//output n
		
		Character result = find(str);
		if(result !=null)
		{
			System.out.println("Find First Non Repeating Char: "+ result);
		}else
			System.out.println("Not found first Non Repeating Char: ");
		

	}
	public static Character find(String str)
	{
		Map<Character,Integer> map = new LinkedHashMap<Character,Integer>();
		for(char ch :str.toCharArray())
		{
			map.put(ch, map.getOrDefault(ch, 0)+1);
			
		}
		//to iterate Map
		for(Map.Entry<Character,Integer> entry: map.entrySet())
		{
			if(entry.getValue()==1)
			{
				return entry.getKey();
			}
		}
		
		return null;
	}

}
