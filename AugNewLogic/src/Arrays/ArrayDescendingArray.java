package Arrays;
import java.util.*;

public class ArrayDescendingArray 
{
	public static void main(String[] args) 
    {
      Integer a[]={3,1,15,9,7,30};
      
      Arrays.sort(a,Collections.reverseOrder());
      System.out.println(Arrays.toString(a));
  }

}
