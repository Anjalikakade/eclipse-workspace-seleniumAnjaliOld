package AllStringRelate;

public class PalindromeString {

	public static void main(String[] args) 
	{
		String str = "abbac";
		
		
		StringBuffer buffer = new StringBuffer(str);
		String rev = buffer.reverse().toString();
		if(str.equals(rev))
		{
			System.out.println("String is Palindrome");
		}
		else
			System.out.println("Not Palindrome");
	}

}
