package AllStringRelate;
import java.util.*;

public class StringCaptitalFirstLettRevOtherLetter {

	public static void main(String[] args) 
	{
		String str ="pune is odd city";
		//output Penu Is Odd Cyti  //capitalfirstLetter and reverse other letter
		String newstr = FirstCapitalReverseOther(str);
		System.out.println(newstr);

	}
	public static String FirstCapitalReverseOther(String str)
	{
		String[] words=str.split("\\W+");
		StringBuilder b = new StringBuilder();
		for(String word :words)
		{
			String rev =new StringBuilder(word.substring(1)).reverse().toString();
			String f = word.substring(0,1).toUpperCase();
			String tword =f +rev;
			b.append(tword).append(" ");
			
			
		}
		return b.toString();
	}

}
