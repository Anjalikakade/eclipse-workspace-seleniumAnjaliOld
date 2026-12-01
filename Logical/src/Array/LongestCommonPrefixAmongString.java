package Array;

public class LongestCommonPrefixAmongString {

	public static void main(String[] args) 
	{
		String a[]= {"automation","autom","autompay","automps"};
		String prefix = findprefix(a);
		System.out.println("Prefix is:" +prefix);
		

	}
	public static String findprefix(String a[])
	{
		String prefix =a[0];
		for(int i=1;i<a.length;i++)
		{
			while(!a[i].startsWith(prefix))
			{
				prefix=prefix.substring(0,prefix.length()-1); 
			}
		}
		return prefix;
	}

}
