package StringAll;
import java.util.*;

public class RemoveDublicateCharacterFromString {

	 public static String removeDublicate(String str)
	    {
	        Set<Character> s= new LinkedHashSet<Character>();
	        StringBuffer b = new StringBuffer();
	        for(char ch :str.toCharArray())
	        {
	            s.add(ch);
	            
	        }
	        for(char c:s)
	        {
	            b.append(c);
	        }
	        return b.toString();
	    }
	    public static void main(String[] args) 
	    {
	        String str ="ababbbcdda";
	        //output abcd
	        String nstr = removeDublicate(str);
	        System.out.println("String :" + str);
	        System.out.println("new String :" + nstr);
	    }

}
