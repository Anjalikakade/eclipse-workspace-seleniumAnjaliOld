package StringAll;

public class RemoveSpecialcharFromString {

	public static void main(String[] args) 
	{
		String str ="a@%b&c_d12";
		//output str = abcd
		
		String nstr = str.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println("String:" + str);
		System.out.println("new String:" + nstr);

	}

}
