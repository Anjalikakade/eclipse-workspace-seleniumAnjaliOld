package StringAll;
import java.util.*;

public class RemoveDublicatewordFromString {

	 public static String removeDublicate(String str)
	    {
	        String a[] =str.split(" ");
	        Set<String> s= new LinkedHashSet<String>();
	        StringBuffer b = new StringBuffer();
	        
	        for(String word :a)
	        {
	            String lword =word.toLowerCase();
	            s.add(lword);
	        }
	        for(String eachword:s)
	        {
	        	b.append(eachword).append(" ");
	        }
	            
	        return b.toString();
	    }
	 
	    public static void main(String[] args) 
	    {
	        String str ="Testing is imp testing is";
	        //output testing is imp
	        String nstr =removeDublicate(str);
	        System.out.println("String:" + str);
	        System.out.println("new String:" + nstr);
	    }
}
