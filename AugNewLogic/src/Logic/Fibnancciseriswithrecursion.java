package Logic;

public class Fibnancciseriswithrecursion
{
	static int count =10,f1 =0,f2=1,f3=0;
    public static void main(String[] args) 
    {
      //fibonancci seris with recursion
      
      System.out.print(f1 + " "+ f2 + " ");
      fibonancci(count-2);
      
  }
  
  public static void fibonancci(int count)
  {
    if(count>0)
    {
      f3=f2+f1;
      System.out.print(f3 +" ");
      f1=f2;
      f2=f3;
      fibonancci(count-1);
      
    }
    
  }

}
