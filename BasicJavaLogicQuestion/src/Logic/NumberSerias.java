package Logic;

public class NumberSerias {

	public static void main(String[] args) 
	{
		// printing series till 5 digits

        int num =5;
        int start =1;
        for(int i=1;i<=num;i++)
        {
            System.out.print(start+" ");
            start +=4;
        }
        
        // other program print serias 1,4,5 below 50 
        System.out.println("********");
        int start1 =1;
        int max =50;
         int num1 =max/4;
        for(int i=0;i<=num1;i++)
        {
            if(start1==max)
            {
                break;
            }
            System.out.print(start1+" ");
            start1 +=4;
        }

	}

}
