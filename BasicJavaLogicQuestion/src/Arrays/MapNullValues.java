package Arrays;
import java.util.*;
public class MapNullValues 
{
	// Online Java Compiler
	// Use this editor to write, compile and run your Java code online
	
   public static void main(String[] args) 
	    {
	        
	        Map<Character,Integer> map = new LinkedHashMap<Character,Integer>();
		        map.put('a',2);
		        map.put('b',3);
		        map.put(null,7);
		        //map will accept unique key value
		        map.put(null,8);    // it will not thrown error it just override with new value ie: null =8
		        map.put('c',null);
		        map.put('d',null);
	       
	        System.out.println(map);
	      
	           
	       
	       
	    }
	}


