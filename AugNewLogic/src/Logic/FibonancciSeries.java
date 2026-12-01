package Logic;

public class FibonancciSeries 
{
	public static void main(String[] args)
    {
      //0,1,1,2,3,5
      int num =10,f1=0,f2=1,f3=0;
      System.out.print(f1 +" "+ f2 +" ");
      for(int i=2;i<=10;i++)
      {
        f3=f2+f1;
        System.out.print(f3 + " ");
        f1=f2;
        f2=f3;
      }
  }

}
