package Arrays;

public class TotalWordStartWithLetter 
{
	 public static void main(String[] args) 
	    {
	      String a[]={"anjali","kbc","Amb","abc","lmk"};
	      //how many word start with a 
	      int count =0;
	      for(String word:a)
	      {
	        if(word.toLowerCase().startsWith("a"))
	        {
	          count++;
	        }
	      }
	      System.out.println("No of word Start with Letter a is:" + count);
	  }

}
