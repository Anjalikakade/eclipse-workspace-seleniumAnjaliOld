package StringAll;
import java.util.*;
public class EachWordVowelCount 
{
	public static void main(String[] args)
    {
        String str="I like java programming";
        //find vowel count in each word i=1, java 2
        String[] a = str.split(" ");
        for(String word:a)
        {
            find(word);
        }
    }
    public static void find(String str)
    {
        char[] c =str.toCharArray();
        int count=0;
        Map<Character,Integer> m = new LinkedHashMap<Character,Integer>();
        for(char ch : c)
        {
            
            if("aeiouAEIOU".indexOf(ch) !=-1)
            {
                count ++;
                m.put(ch,m.getOrDefault(ch,0)+1);
            }
            
        }
         System.out.println(str +" " + "Present vowel: " + count);
        //print each word with map
         if(!m.isEmpty())
         {
             for(Map.Entry<Character,Integer> entry :m.entrySet())
                {
    
                    
                        System.out.println(entry.getKey()+":"+entry.getValue());
                    
                }
         }
    }
}
