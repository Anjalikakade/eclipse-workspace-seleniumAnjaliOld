package StringAll;

public class FindNumberOfDigitString 
{
	 public static void main(String[] args) 
	    {
	        String str = "anjal3i126";
	        char a[]= str.toCharArray();
	        int digit=0;
	        //1. way one 
	       // for(char ch : a)
	        //{
	        //    if(Character.isDigit(ch))
	        //    digit++;
	       // }
	        
	        //2.way two
	        for(int i=0;i<=str.length()-1;i++)
	        {
	            if(Character.isDigit(str.charAt(i)))
	            digit++;
	        }
	        System.out.println("String :" +str);
	        System.out.println("Digit :" + digit);
	    }

}
