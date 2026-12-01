package Arrays;

import java.util.Arrays;

public class SortArray {

	public static void main(String[] args) 
	{
		int num[]= {73,3,1,7,4,9,8,16,82};
		
		Arrays.sort(num);
		//for(int n:num)
		/*{
			System.out.print(n+" ");
		}*/

		System.out.println("sorted Array :" + Arrays.toString(num));
	}

}
