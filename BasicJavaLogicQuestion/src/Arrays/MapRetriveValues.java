package Arrays;
import java.util.*;
public class MapRetriveValues
{
	// Online Java Compiler
	// Use this editor to write, compile and run your Java code online
	
	    public static void main(String[] args) 
	    {
	        Map<Character,Integer> map = new HashMap<Character,Integer>();
	        map.put('a',2);
	        map.put('b',3);
	        map.put('c',7);
	       Set<Character> s= map.keySet();
	       for(char ch:s)
	       {
	           System.out.println(ch);
	       }
	       Collection<Integer> s1=map.values();
	       for(int i :s1)
	       {
	           System.out.println(i);
	       }
	        System.out.println(map);
	    }
	}


