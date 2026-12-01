package Arrays;
import java.util.*;

public class RemoveDublicateFromArray {

	public static void main(String[] args)
    {
      
      int[] a = {3,1,2,2,3,7,6};
      //output 3,1,2,7,6 
      Set<Integer> s= new LinkedHashSet<Integer>();
      for(int i: a)
      {
        s.add(i);
      }
      for(int b:s)
      {
        System.out.print(b+" ");
      }
  }

}
