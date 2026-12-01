package AllStringRelate;


import java.util.HashMap;
import java.util.Map;

public class OccurenceOfAllCharacterInString {

	public static void main(String[] args)
	{
		String str ="pune is good city p";
		OccurenceofCharacter(str);
		
		

	}
	public static void OccurenceofCharacter(String str)
	{
		Map<Character,Integer> map = new HashMap<Character, Integer>();
		for(char ch:str.toCharArray())
		{
			if(map.containsKey(ch))		
			{
				map.put(ch, map.get(ch)+1);
			}
			else
			{
				map.put(ch, 1);
			}
		}
		//print hashmap value entryset method will use to retuan all map key paire value
		for(Map.Entry<Character, Integer> entry:map.entrySet())
		{
			System.out.println(entry.getKey()+":"+entry.getValue());
		}
	}

}
