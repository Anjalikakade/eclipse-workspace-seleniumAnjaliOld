package Logic;

public class FactorialNumber 
{
	public static void main(String[] args) 
    {
      int num =5;
      //output = 5*4*3*2
      int fact =1;
      
      for(int i=1;i<=num;i++)
      {
        fact = fact*i;
      }
      System.out.println("factorial of Number "+num+" is" +": " + fact);
  }

}
