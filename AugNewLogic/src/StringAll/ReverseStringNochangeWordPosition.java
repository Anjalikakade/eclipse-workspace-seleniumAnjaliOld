package StringAll;

public class ReverseStringNochangeWordPosition {

	public static void main(String[] args) 
	{
		// reverse string with word.not reversed whole String.not changed word position
		String str = "I am in a pune City";
		String s[]=str.split(" ");
		StringBuffer b = new StringBuffer();
		for(String word : s)
		{
			StringBuffer n =new StringBuffer(word).reverse();
			b.append(n).append(" ");
		}
		System.out.println("original String :" + str);
		
		System.out.println( "reverse String :" + b.toString());

	}

}
