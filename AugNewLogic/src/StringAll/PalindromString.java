package StringAll;

public class PalindromString {

	 public static void main(String[] args) 
	    {
	        String str ="level";
	        StringBuffer b = new StringBuffer(str);
	        String rev =b.reverse().toString();
	        if(str.equals(rev))
	        {
	            System.out.println("Palindrom");
	            
	        }
	        else
	        System.out.println("Not Palindrom");
	        
	        System.out.println("Try programiz.pro");
	    }

}
