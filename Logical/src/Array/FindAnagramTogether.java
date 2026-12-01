package Array;

import java.util.Arrays;
import java.util.*;

public class FindAnagramTogether {

	public static void main(String[] args) 
	{
		String a[]= {"bat","tab","tap","pat","atp"};
		// output will be[bat,tab]
		//[tap,pat,atp]
		find(a);
		

	}
	public static void find(String a[])
	{
		Map<String,List<String>> map = new HashMap<>();
		for(String word:a)
		{
			char c[]=word.toCharArray();
			Arrays.sort(c);
			String sorted = new String(c);
			if(!map.containsKey(sorted))
			{
				map.put(sorted, new ArrayList<>());
			}
			map.get(sorted).add(word);  // add word in to ArrayList
		}
		//print gropu of list so will print ma.value
		for(List<String> g :map.values())
		{
			System.out.println(g);
		}
	}

}
