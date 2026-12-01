package Arrays;
import java.util.*;
public class TotalWordStartWithLetter
{
	// Online Java Compiler
	// Use this editor to write, compile and run your Java code online
	
	    public static void main(String[] args) 
	    {
	        
	      String[] a={"anj","anm","axc","tyu"};
	      
	     
	      int count =0;
	      //output no of word staring with a
	      for(String str:a)
	      {
	          if(str.toLowerCase().startsWith("a"))
	          {
	              count ++;
	          }
	      }
	        System.out.println("Total word start with letter A is:"+count);
	        System.out.println("String Array:"+ Arrays.toString(a));
	       
	        ArrayList<String> aa =new ArrayList<>(Arrays.asList(a));
	      //how to convert array into ArrayList
	           //List<String> as= Arrays.asList(a);
	           System.out.println(aa);
	       
	       
	    }
	}


