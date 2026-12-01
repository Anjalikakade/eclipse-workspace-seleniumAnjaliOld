package StringAll;
import java.util.*;

public class OccuranceAllCharFromStringwithSpace {

	 public static void main(String[] args) {
	        String str ="level low";
	        //find occurance of all character
	        occurance(str);
	        System.out.println("Try programiz.pro");
	    }
	    public static void occurance(String str)
	    {
	        Map<Character,Integer> map = new LinkedHashMap<Character,Integer>();
	        for(char ch : str.toCharArray())
	        {
	        	//if(ch==' ') continue;
	            if(map.containsKey(ch))
	            {
	                map.put(ch,map.get(ch)+1);
	            }
	            else
	            map.put(ch,1);
	        }
	        //Print map
	        for(Map.Entry<Character,Integer> entry:map.entrySet())
	        {
	        System.out.println(entry.getKey()+":"+ entry.getValue());
	        }
	    }

}
