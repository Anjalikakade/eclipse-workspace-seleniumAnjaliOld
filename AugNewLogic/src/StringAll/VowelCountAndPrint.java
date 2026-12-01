package StringAll;
import java.util.*;
public class VowelCountAndPrint {

	public static void main(String[] args) 
	{
		String str ="anjali kakade";
		//find vowel count
		Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
		map.put('a',0);
		map.put('e',0);
		map.put('i',0);
		map.put('o',0);
		map.put('u',0);
		int count =0;
		for(char ch: str.toCharArray())
		{
			if(map.containsKey(ch))
			{
				map.put(ch, map.getOrDefault(ch, 0)+1);
			}
		}
		//iterate map
		for( Map.Entry<Character,Integer> entry: map.entrySet())
		{
			if(entry.getValue()>=1)
			{
				count++;
				System.out.println(entry.getKey()+ ":" + entry.getValue());
			}
		}
		
		System.out.println("Vowel Count is :"+ count);
				

	}

}
