package Logic;
import java.util.*;
public class MissingNumber {

	public static void main(String[] args) 
	{
		 //find the missing number;
        int[] a={1,2,3,4,5,7,8,9};
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        int size=a.length;
        int max=a[size-1];
        System.out.println(max);
        int esum = (max*(max+1))/2;
        System.out.println(esum);
        int asum=0;
        for(int i=0;i<size;i++)
        {
            asum +=a[i];
        }
         System.out.println(asum);  
         int missing=asum-esum;
         System.out.println("missing num:"+ missing); 

	}

}
