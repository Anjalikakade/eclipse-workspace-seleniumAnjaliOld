package Arrays;

public class ArraySecondHighestNumber 
{
	// Online Java Compiler
	// Use this editor to write, compile and run your Java code online
	
	    public static void main(String[] args) 
	    {
	        int temp;
	        
	       int[] a={30,10,15,60,20,50};
	       int s=a.length;
	       for(int i=0;i<a.length;i++)
	       {
	           for(int j=i+1;j<a.length;j++)
	           {
	               if(a[i]>a[j])
	               {
	                   temp=a[i];
	                   a[i]=a[j];
	                   a[j]=temp;
	               }
	           }
	       }
	       
	       for(int k:a)
	       {
	        System.out.println(k);
	           
	       }
	       System.out.println("Second Highest:"+ a[s-2]);
	    }
	}


