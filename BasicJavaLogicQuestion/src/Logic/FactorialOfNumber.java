package Logic;

public class FactorialOfNumber {

	public static void main(String[] args)
	{
		int num =6;
		//output 120 : 5*4*3*2*1
		int fact =1;
		for(int i=1;i<=num;i++)
		{
			fact = fact*i;
		}
		
		System.out.println("Factorial of "+ " "+ num + " " + "is :"+ fact);
	}

}
