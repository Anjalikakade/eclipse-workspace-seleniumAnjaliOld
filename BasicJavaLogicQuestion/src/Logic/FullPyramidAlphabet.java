package Logic;

public class FullPyramidAlphabet {

	public static void main(String[] args)
	{
		int n=5;
		char ch='A';
		//iterate for rows
		for(int i=1;i<=n;i++)
		{
			//print space
			for(int j=n;j>i;j++)
			{
				System.out.print(" ");
			}
			//print Alphabet values
			for(int k=0;k < i;k++)
			{
				System.out.print((char)(ch+k)+" ");
			}
			System.out.println("");
		}

	}

}
