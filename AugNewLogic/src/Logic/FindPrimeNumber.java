package Logic;

public class FindPrimeNumber 
{
	public static void main(String[] args) 
    {
      int num =5;
      if(isPrime(num))
      {
        System.out.println("Number is a Prime Number :" + num);
      }else 
      System.out.println("Not Prime Number :" + num);
      
  }
  public static boolean isPrime(int num)
  {
    if(num<=1)
    {
      return false;
    }
    for(int i=2;i<Math.sqrt(num);i++)
    {
      if(num % i==0)
      {
        return false;
      }
    }
    return true;
  }

}
