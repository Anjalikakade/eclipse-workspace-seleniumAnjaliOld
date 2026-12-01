package Logic;

public class FullPyramid 
{
	public static void main(String[] args)
    {
      int num =5;
      //to print row
      for(int i=1;i<=num;i++)
      {
        //to print space 
          for(int j=num;j>i;j--)
          {
            System.out.print(" ");
          }
        
        //to print *
        for(int k=0;k<(2*i)-1;k++)
        {
          System.out.print("*"+" ");
        }
        System.out.println("");
      }
  }

}
