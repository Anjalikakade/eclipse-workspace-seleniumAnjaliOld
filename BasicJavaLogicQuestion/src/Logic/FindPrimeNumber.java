package Logic;

public class FindPrimeNumber {

	public static void main(String[] args) 
	{
		if (isPrime(6))
			System.out.println("Is a Prime number");
		else
			System.out.println("Not Prime Number");
	}
	public static boolean isPrime(int num)
	{
		if(num<=1)
		{
			return false;
		}
		for(int i=2;i<=Math.sqrt(num);i++)
		{
			if(num % i == 0)
			{
				return false;
			}
		}
		return true;
	}
}
