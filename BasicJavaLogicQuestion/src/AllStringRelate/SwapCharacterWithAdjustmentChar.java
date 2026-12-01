package AllStringRelate;

import java.util.ArrayList;
import java.util.List;

public class SwapCharacterWithAdjustmentChar
{

	public static void main(String[] args) 
	{
		String str="i love my country";
		//output i olve ym ocntry
		
		String newstr =SwapCharacter(str);
		System.out.println(str);
		System.out.println(newstr);

	}

	public static String SwapCharacter(String str)
	{
		char[] ch = str.toCharArray();  
		for(int i=0;i<ch.length-1;i++)    //for first ite i=0; for 2 ite i=2 bc two time icrement i,third iteration i =4
		{
			if(ch[i] !=' ' && ch[i+1] !=' ')
			{
				char temp=ch[i];
				ch[i]=ch[i+1];
				ch[i+1]=temp;
				i++;
			}
		}
		
		return new String(ch);
	}
}
