package Logic;

public class NumberSeries 
{
	 public static void main(String[] args)
	    {
	      //print serias as 1,5,9,13,17   till 5 Number 
	      int start =1;
	      for(int i=1;i<=5;i++)
	      {
	        System.out.print(start+" ");
	        start +=4;
	      }
	      
	      System.out.println("************ ");
	      int start1 =1;
	      //print series 1,5,9,13,17,21 till numb 50
	      int num =50;
	      int it=num/4;
	      for(int i=0;i<=it;i++)
	      {
	        System.out.print(start1+" ");
	        start1 +=4;
	      }
	  }

}
