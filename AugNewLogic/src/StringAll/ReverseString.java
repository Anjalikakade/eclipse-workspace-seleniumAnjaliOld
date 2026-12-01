package StringAll;

public class ReverseString {

	public static void main(String[] args)
	{
		System.out.println("Hii");
		String str ="pune";
		// output ytic enup 
		
		String rev ="";
		
		//1. by using concate and charAt method
		/*for(int i =str.length()-1;i>=0;i--)
		{
			rev =rev +str.charAt(i);
		}*/
		
		//2. using charArray -convert string into chararray
		 char a[]= str.toCharArray();
		 for(int i= a.length -1;i>=0;i--)
		 {
			 rev =rev+ a[i];
		 }
		 
		System.out.println("original String :"+ str);
		System.out.println("Reverse String:" + rev);
		 
		 //3. by using string buffer class
		
		StringBuffer s = new StringBuffer(str);
		System.out.println("reverse with StringBuffer :" + s.reverse());

	}

}
