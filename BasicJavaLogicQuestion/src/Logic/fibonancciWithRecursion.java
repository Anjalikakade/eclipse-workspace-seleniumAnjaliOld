package Logic;

public class fibonancciWithRecursion 
{
	static int n1=0, n2=1,n3,i;
	public static void fibonancciRecursion(int count)
	{
		if(count>0)
		{
			n3=n1+n2;
			n1=n2;
			n2=n3;
			System.out.print(" " +n3);
			fibonancciRecursion(count-1);
		}
		
		
	}

	public static void main(String[] args) 
	{
		System.out.print(n1+" " + n2);
		int count=10;
		fibonancciRecursion(count-2); //bcz two numbers are alredy printed

	}

}
