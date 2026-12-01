package AllStringRelate;
import java.util.*;
public class VowelCountAndPrint {

	public static void main(String[] args) 
	{
		String str="anjali kakade";
        Map<Character,Integer> map = new HashMap<>();
        map.put('a',0);
        map.put('e',0);
        map.put('o',0);
        map.put('u',0);
        map.put('i',0);
        for(char ch : str.toCharArray())
        {
            if(map.containsKey(ch))
            {
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
        }
        int count=0;
        for(Map.Entry<Character,Integer> entry: map.entrySet())
        {
            if(entry.getValue()>=1)
            {
                count++;
                 System.out.println(entry.getKey()+":"+entry.getValue());
                 
            }
            
        }
        System.out.println("Vowels Present:"+" "+"Count is:"+count);

	}

}
