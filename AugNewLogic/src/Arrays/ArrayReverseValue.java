package Arrays;
import java.util.*;
public class ArrayReverseValue 
{
	 public static void main(String[] args) 
	    {
	      String[] a={"abc","cfd","ecx","raw"};
	      //output Cba ,Dfc ,Xec,
	      String output[]=new String[a.length];
	      for(int i=0;i<=a.length-1;i++)
	      {
	        output[i]=Reverse(a[i]);
	      }
	      
	      System.out.println(Arrays.toString(output));
	      System.out.println(String.join(" ", output));
	  }
	  
	  public static String Reverse(String str)
	  {
	    String b = new StringBuffer(str).reverse().toString();
	    String f = b.substring(0,1).toUpperCase();
	    String r = b.substring(1);
	    return f+r;
	    
	  }

}
