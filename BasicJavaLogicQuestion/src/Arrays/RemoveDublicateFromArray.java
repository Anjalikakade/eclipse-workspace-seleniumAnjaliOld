package Arrays;
import java.util.*;
public class RemoveDublicateFromArray {

	public static void main(String[] args) 
	{
		int[] array = {3,1,3,4,7,8,4,5};
		Set<Integer> set = new HashSet<Integer>();
		
		for(int i=0;i<array.length;i++)
		{
			if(!set.contains(array[i]))
			{
				set.add(array[i]);
			}
			
		}
		for(int a:set)
		{
			System.out.println(a);
		}
	}

}
