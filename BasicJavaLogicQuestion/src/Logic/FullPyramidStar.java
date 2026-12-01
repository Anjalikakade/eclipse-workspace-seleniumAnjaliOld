package Logic;

public class FullPyramidStar {

	public static void main(String[] args) 
	{
		int n=5;
		//n defines no of row
		for(int i=1;i<=n;i++)
		{
			//print space
			for(int j=n;j>i;j--)
			{
				System.out.print(" ");
			}
			//print Star
			for(int k=0;k<(2*i)-1;k++)
			{
				System.out.print("*" +" ");
			}
			System.out.println("");
		}

	}

}
