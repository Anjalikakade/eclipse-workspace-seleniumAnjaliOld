package StringAll;

public class OccuranceOfWordInString 
{
	 public static void main(String[] args) 
	    {
	        String str ="pune is one city one high pune";
	        int count = occurance(str,"pune");
	        System.out.println("String : "+ str);
	        System.out.println("Count of pune : "+ count);
	    }
	    public static int occurance(String str,String sub)
	    {
	        String a[]=str.split(" ");
	        int count=0;
	        for(String word : a)
	        {
	            if(word.equals(sub))
	            count++;
	        }
	        return count;
	    }

}
