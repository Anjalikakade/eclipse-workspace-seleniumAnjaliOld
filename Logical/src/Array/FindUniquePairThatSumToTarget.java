package Array;
import java.util.*;

public class FindUniquePairThatSumToTarget {

	public static void main(String[] args) 
	{
		int a[] = {1,5,1,7,-1,5};
		int target=6;
		Set<String> s= new LinkedHashSet<String>();
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				
				if(target == a[i]+a[j])
				{
					int num1=Math.min(a[i],a[j]);
					int num2=Math.max(a[i],a[j]);
					String pair= num1 +","+num2;
					if(!s.contains(pair))
					{
						s.add(pair);
					}
					
				}
			}
		}
		//print pair
		for(String k:s)
		{
			System.out.println(k);
		}

	}

}
