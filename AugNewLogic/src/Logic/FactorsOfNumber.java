package Logic;

public class FactorsOfNumber 
{
	public static void main(String[] args) 
    {
      int num =24;
      //output factors of num 2*12,3*8,4*6 
      for(int i=1;i<=num;i++)
      {
        if(num%i==0)
        {
          int d=num/i;
          System.out.println(i + "*"+ d +"=" + num);
        }
      }
  }

}
