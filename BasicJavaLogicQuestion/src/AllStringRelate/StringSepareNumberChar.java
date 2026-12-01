package AllStringRelate;

public class StringSepareNumberChar 
{

	public static void main(String[] args)
	{
		String n="ddr344Hhg876";
        StringBuffer name= new StringBuffer();
        StringBuffer num= new StringBuffer();
        for(char ch : n.toCharArray())
        {
            if(Character.isDigit(ch))
            {
                num.append(ch);
            }
            else
            {
                name.append(ch);
            }
        }
        System.out.println("Name: "+name.toString());
        System.out.println("Number: " +num.toString());
        System.out.println("Try programiz.pro");

	}

}
