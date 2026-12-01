package Logic;

public class SwapVariableWithoutTemp {

	public static void main(String[] args) 
	{
		int a=5;
		int b=15;
		System.out.println("Orginal Variables:"+" "+"a="+a+" "+"b="+b);
		
		//Swap by using Arithmetic operation
		a=a+b;  // 20
		b=a-b;  // 5
		a=a-b;
		
		System.out.println("Swapping Variables:"+" "+"a="+a+" "+"b="+b);
	}

}
