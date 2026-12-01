package StringAll;

public class ReverseFirstWordFromString {

	public static void main(String[] args) 
	{
		String str ="welcome to world";
		//output emoclew to world
		
		String a[] = str.split(" ",2);
		String f = new StringBuffer(a[0]).reverse().toString();
		String nstr= f +" "+ a[1];
		System.out.println("new String :" +  nstr);

	}

}
