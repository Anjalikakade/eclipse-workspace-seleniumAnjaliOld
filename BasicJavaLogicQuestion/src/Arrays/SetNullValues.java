package Arrays;
import java.util.*;
public class SetNullValues 
{
	// Online Java Compiler
	// Use this editor to write, compile and run your Java code online
	
	   public static void main(String[] args) 
	    {
		   //if we try to add null values in treeset get error as nullpointer execpetion 
	        
	        //TreeSet<Character> s = new TreeSet<Character>(); 
		   
		   Set<Character> s = new HashSet<Character>();  
	       s.add('a');
	       s.add('b');
	       s.add('c');
	       s.add('c');
	       s.add(null);
	       s.add(null);
	        System.out.println(s);
	      
	           
	       
	       
	    }
	}


