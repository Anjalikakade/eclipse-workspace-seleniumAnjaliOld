package StringAll;

public class StringBalanced 
{
	 public static void main(String[] args) 
	    {
	         String str="(an{)lk}{(";
	       boolean result = check(str);
	       if(result)
	       {
	           System.out.println("is a balanced:");
	       }
	       else
	        System.out.println("Not a balanced:");
	        System.out.println("Try programiz.pro");
	    }
	    public static boolean check(String str)
	    {
	        int count=0;
	        char[] a =str.toCharArray();
	        for(char ch : a)
	        {
	            if(ch =='(' || ch=='{' || ch=='[')
	            {
	                count++;
	            }
	            else if(ch ==')' || ch=='}' || ch==']')
	            {
	                count --;
	            }
	            if(count < 0)
	            return false;
	        }
	        //as below method return count ==0 but if count is positive ie 2 so return will falsenas no condition matched
	        return count ==0; // return true or false // 
	    }

}
