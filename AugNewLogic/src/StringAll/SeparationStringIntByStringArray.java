package StringAll;
import java.util.*;

public class SeparationStringIntByStringArray {

	public static void main(String[] args) 
	{
		String str[] = {"anjali",String.valueOf(123),"kakade",String.valueOf(672),String.valueOf(98)};
		List<String> name=new ArrayList<>();
		List<Integer> num=new ArrayList<>();
		for(String s:str)
		{
			if(s.matches("\\d+"))
			{
				num.add(Integer.parseInt(s));
			}else
				name.add(s);
		}
		
		for(String w :name)
		{
			System.out.print(w+" ");
		}
		System.out.println(num);

	}

}
