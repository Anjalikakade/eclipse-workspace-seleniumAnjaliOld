package Logic;

public class PalindromeNumber {

	public static void main(String[] args) 
	{
		int num =3443;
		int reverse = checkPalindrome(num);
		if(num == reverse)
		{
			System.out.println("Number is palindrome");
		}
		else
			System.out.println("Not palindrome");

	}
	public static int checkPalindrome(int num)
	{
		int rev=0;
		while(num>0)
		{
			rev = rev*10 + num%10 ;
			num =num/10;
		}
		return rev;
	}

}
