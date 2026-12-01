package AllStringRelate;

public class ReverseString {

	public static void main(String[] args) 
	{
		String str = "Anushka karan";   // akhsuna
		String rev="";
		
		// 1. by using concate and charAt method
		for(int i =str.length()-1;i>=0;i--)
		{
			rev =rev + str.charAt(i);
		}
		
		System.out.println("Reverse 1:" +rev); 
		
		/*// 2. using charArray -convert string into chararray
		char a[]=str.toCharArray();
		for(int i= a.length-1;i>=0;i--)
		{
			rev = rev + a[i];
		}
		System.out.println("Reverse 2:" +rev);	*/
		
		
		/*//3. using String buffer Class
		
		StringBuffer s = new StringBuffer(str);
		System.out.println("Reverse : " +s.reverse());*/
	}
	

}
