package StringAll;

public class ReverseSeqOfString {

	public static void main(String[] args)
	{
		String str ="welcome to world";
		//output world to welcome
		
		StringBuffer b = new StringBuffer();
		String a[] = str.split(" ");
		for(int i= a.length -1;i>=0;i--)
		{
			b.append(a[i]).append(" ");
		}
		
		System.out.println("String :" + str);
		System.out.println("new String :" + b.toString());

	}

}
