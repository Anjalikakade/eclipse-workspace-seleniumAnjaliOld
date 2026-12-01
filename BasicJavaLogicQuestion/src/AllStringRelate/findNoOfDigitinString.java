package AllStringRelate;

public class findNoOfDigitinString 
{

	public static void main(String[] args) 
	{
		String s="Anjali1234";
		int digit=0;
		for(int i=0;i<s.length();i++)
		{
			if(Character.isDigit(s.charAt(i)))
			{
				digit++;
			}
		}
		System.out.println(digit);
	}

}
