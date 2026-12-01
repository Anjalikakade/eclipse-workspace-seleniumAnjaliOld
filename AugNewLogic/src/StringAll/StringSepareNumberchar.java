package StringAll;

public class StringSepareNumberchar
{
	public static void main(String[] args) 
    {
      String str ="b1c2v3f45g";
      //output name =bcvfg num = 2345 
      
      StringBuffer name = new StringBuffer();
      StringBuffer num = new StringBuffer();
      for(char ch : str.toCharArray())
      {
        if(Character.isDigit(ch))
        {
          num.append(ch);
        }
        else 
        name.append(ch);
        
      }
      
      System.out.println("Name :" + name.toString());
      System.out.println("Number :" + num.toString());
  }

}
