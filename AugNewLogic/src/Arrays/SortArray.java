package Arrays;
import java.util.*;
public class SortArray {

	public static void main(String[] args) 
	{
		int num[]= {73,3,1,7,4,9,8,16,82};
		int a[]=new int[num.length];
				//sort Array
		Arrays.sort(num);
		System.out.print(Arrays.toString(num));
		System.out.println("*****");
	//in descending order
		for(int i=num.length-1;i>=0;i--)
		{
			a[i]=num[i];
		}
		System.out.print(Arrays.toString(a));
	}

}
