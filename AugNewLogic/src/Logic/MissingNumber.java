package Logic;
import java.util.*;

public class MissingNumber 
{
	 public static void main(String[] args) 
	    {
	      
	      int a[]={1,2,3,4,5,7,8,9};
	      int asum =0;
	      //find missing Number 
	      Arrays.sort(a);
	      System.out.println("Array as String:"+ Arrays.toString(a));
	      int length =a.length;
	      int maxnumber =a[length-1];
	      System.out.println("Maxnumber: "+maxnumber);
	      int expectedsum = (maxnumber*(maxnumber+1))/2;
	       System.out.println("Expectedsum: "+expectedsum);
	       //find actucal array sum 
	      
	       for(int i=0;i<=length-1;i++)
	       {
	         asum +=a[i];
	       }
	       System.out.println("Actaulsum: "+asum);
	       int missingnum = expectedsum-asum;
	       System.out.println("Missing Number : "+missingnum);
	  }

}
