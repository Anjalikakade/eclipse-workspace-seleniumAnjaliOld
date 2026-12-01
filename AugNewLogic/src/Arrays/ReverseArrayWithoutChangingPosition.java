package Arrays;

import java.util.Arrays;

public class ReverseArrayWithoutChangingPosition 
{
	public static void main(String[] args) 
    {
        String[] a ={"anjali","kakade","pune"};
        //reverse array without changing position
        for(int i=0;i<a.length;i++)
        {
            a[i]=new StringBuffer(a[i]).reverse().toString();
        }
        System.out.println(String.join(" ",a)); 
        //or below
       System.out.println(Arrays.toString(a));
        System.out.println("Try programiz.pro");
    }

}
