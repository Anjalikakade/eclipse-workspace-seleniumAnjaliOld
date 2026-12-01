package StringAll;
import java.util.*;

public class StringAnagrams 
{
	 public static void main(String[] args)
	    {
	  
	      String str1 ="listen";
	      String str2 ="silent";
	      boolean result =find(str1,str2);
	      if(result)
	      {
	        System.out.println("String are Anagrams:");
	      }
	      else 
	      System.out.println("String are Not anagrams:");
	  }
	  
	  public static boolean find(String str1,String str2)
	  {
	    char a[] = str1.toCharArray();
	    char a1[] =str2.toCharArray();
	    if(a.length != a1.length)
	    return false;
	    
	    //sort the Array 
	    Arrays.sort(a);
	    Arrays.sort(a1);
	    System.out.println(Arrays.toString(a));
	    System.out.println(Arrays.toString(a1));
	    return Arrays.equals(a,a1);
	  }

}
