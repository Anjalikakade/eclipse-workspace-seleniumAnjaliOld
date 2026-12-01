package Logic;

public class SwapVariablewithTemp {

	public static void main(String[] args) 
	{
		int a=5;
		int b=15;
		int temp=0;
		System.out.println("Orginal Variables:"+" "+"a="+a+" "+"b="+b);
		temp=a;
		a=b;
		b=temp;
		System.out.println("After Swapping:"+" "+"a="+a+" "+"b="+b);

	}

}
