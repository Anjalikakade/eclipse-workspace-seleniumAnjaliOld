package AllStringRelate;

public class ReverseSeqOfString {

	public static void main(String[] args) 
	{
		//reverse sequence of string
        String str="Welcome to Capgemini ";
        String[] a = str.split("\\W+");
        StringBuffer b = new StringBuffer();
        for(int i=a.length-1;i>=0;i--)
        {
            b.append(a[i]).append(" ");
        }
       
        System.out.println("Original: "+str);
        System.out.println("new str:"+ b.toString());
        System.out.println("Try programiz.pro");

	}

}
