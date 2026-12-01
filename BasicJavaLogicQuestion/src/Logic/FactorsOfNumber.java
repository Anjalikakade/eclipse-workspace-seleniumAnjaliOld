package Logic;

public class FactorsOfNumber {

	public static void main(String[] args)
	{
		 //product of two  num is 24 like 12*2, 6*4
        int num =24;
        for(int i=1;i<=num;i++)
        {
            if(num%i==0)
            {
                int d=num/i;
                System.out.print(i+"*"+ d+"= "+num);
                 System.out.println();
            }
           
        }

	}

}
