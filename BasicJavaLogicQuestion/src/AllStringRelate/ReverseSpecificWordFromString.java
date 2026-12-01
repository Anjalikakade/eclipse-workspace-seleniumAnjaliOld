package AllStringRelate;

public class ReverseSpecificWordFromString
{

	public static void main(String[] args) 
	{
		String str="i am moving forward always";
        StringBuffer b= new StringBuffer();
        String[] a=str.split("\\W+");
        for(String s: a)
        {
            if(s.equals("forward"))
            {
            String rev = new StringBuffer(s).reverse().toString();
            b.append(rev).append(" ");
            }
            else
            {
                b.append(s).append(" ");
            }
        }
        System.out.println("Number: " +b.toString());
        System.out.println("Try programiz.pro");

	}

}
