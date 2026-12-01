package Logic;

public class fibonancciSeries {

	public static void main(String[] args) 
	{
		//0,1,1,2,3,4,
		int n1=0, n2=1,n3,i,count =10;
		System.out.print(n1+" " + n2);
		for(i=2;i<10;i++)
		{
			n3=n2+n1;
			System.out.print(n3+" ");
			n1=n2;
			n2=n3;
		}

	}

}
