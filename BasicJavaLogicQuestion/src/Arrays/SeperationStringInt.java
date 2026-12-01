package Arrays;
import java.util.*;
public class SeperationStringInt {

	public static void main(String[] args) 
	{
		String[] a= {"anjali",String.valueOf(123),"kakade",String.valueOf(345),String.valueOf(987)};
		
        List<String> name= new ArrayList<>();
        List<Integer> num= new ArrayList<>();
        for(String str : a)
        {
            if(str.matches("\\d+"))
            {
                num.add(Integer.parseInt(str));
            }
            else
            {
                name.add(str);
            }
        }
        System.out.println(name);
        System.out.println(num);
        
        // we can do by using obejct array as well
        Object[] o={"anjali",123,"kakade",345,987};
        List<String> name1= new ArrayList<>();
        List<Integer> num1= new ArrayList<>();
        for(Object obj:o)
        {
        	if(obj instanceof String)
        	{
        		name1.add((String)obj);
        	}
        	else if(obj instanceof Integer)
        	{
        		num1.add((Integer)obj);
        	}
        		
        }
        //by using Object array
        System.out.println("Name: " +name1);
        System.out.println("Number: "+num1);
	}

}
