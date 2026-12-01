package StringAll;

import java.util.Arrays;

public class SwapCharacterwithAdjustmentChar
{
	public static void main(String[] args) 
    {
      String str ="i like pune city";
      //output i ilek upen icyt
      
      String nstr = swapCharacter(str);
      System.out.println("String : " + str);
      System.out.println("New String : " + nstr);
  }
  
  public static String swapCharacter(String str)
  {
    char a[] = str.toCharArray();
    for(int i=0;i<=a.length-1;i++)
    {
      if(a[i]!=' '&& a[i+1]!=' ')
      {
        char temp=a[i];
        a[i]=a[i+1];
        a[i+1]=temp;
        i++;
      }
    }
    
    return new String(a);
    //return a.toString();
    
    
    
  }
	

}
