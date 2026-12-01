package StringAll;
import java.util.*;
public class SeperationStringIntByObjectArray {

	public static void main(String[] args) 
	{
		Object a[]= {"anjali",234,"kakade",543,12};
		List<String> name = new ArrayList<>();
		List<Integer> num = new ArrayList<>();
		
		for(Object obj : a)
		{
			if(obj instanceof String)
			{
				name.add((String)obj);
			}else if(obj instanceof Integer)
				num.add((Integer)obj);
		}
		System.out.println(name);
	      System.out.println(num);

	}

}
