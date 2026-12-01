package StringAll;

public class ReverseSpecificWordFromString {

	public static void main(String[] args) {
		String str = "I am in a Pune city";
		//output I am in a enup city
		
		String a[] =str.split(" ");
		StringBuffer b = new StringBuffer();
		for(String word :a)
		{
			if(word.equalsIgnoreCase("pune"))
			{
				StringBuffer s= new StringBuffer(word.toLowerCase()).reverse();
				b.append(s).append(" ");
			}
			else
			{
				b.append(word).append(" ");
			}
		}
		System.out.println("reverse String :" + b.toString());

	}

}
