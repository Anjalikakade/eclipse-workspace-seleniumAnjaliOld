package Array;



public class ArrayFindCountFirstDigit {

	public static void main(String[] args) 
	{
		
	   String a[]= {"12gv","23kn","12ok","2kn","23rd"}; 
	   int count12=0,count23=0,count2=0;
	   for(String s:a)
	   {
		   if(s.startsWith("12"))
		   {
			   count12++;
		   }else if(s.startsWith("23"))
		   {
			   count23++;
			   count2++;
			} else if(s.startsWith("2")) 
			{ 
				count2++; 
			}
				 
	   }
	   System.out.println("Count for 12:" + count12);
	   System.out.println("Count for 23:" + count23);
	   System.out.println("Count for 2:" + count2);

	}

}
