package StringAll;

public class StringCapitalFirstLetterReverseRemaining 
{
	public static void main(String[] args) 
    {
      String str ="pune is odd City";
      //output Penu Is Odd Cyti
      
      String nstr = reverse(str);
      System.out.println("String :" + str);
      System.out.println("new String :" + nstr);
  }
  
  public static String reverse(String str)
  {
    StringBuffer b = new StringBuffer();
    String a[] =str.split(" ");
    for(String word :a)
    {
      String rev =new StringBuffer(word.substring(1)).reverse().toString();
      String f = word.substring(0,1).toUpperCase();
      String fword = f+ rev;
      b.append(fword).append(" ");
    }
    return b.toString();
  }

}
