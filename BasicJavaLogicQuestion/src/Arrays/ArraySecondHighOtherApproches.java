package Arrays;

public class ArraySecondHighOtherApproches 
{

	
	    public static void main(String[] args) 
	    {
	        
	       int[] a={12,35,15,60,20,100};
	       int highest=a[0];
	       int SecondHigh=0;
	       for(int i=1;i<a.length;i++)
	       {
	           if(a[i]>highest)
	           {
	               SecondHigh=highest;
	               highest=a[i];
	              
	           }
	           else if(a[i]>SecondHigh && a[i]!=highest)
	           {
	               SecondHigh=a[i];
	           }
	       }
	       
	       
	        System.out.println("Second High:" +SecondHigh );
	        System.out.println("High: " +highest );
	           
	       
	       
	    }
	}

