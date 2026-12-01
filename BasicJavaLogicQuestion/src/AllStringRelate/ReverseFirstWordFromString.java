package AllStringRelate;

public class ReverseFirstWordFromString {

	public static void main(String[] args) 
	{
		//reverse first word of string
        String str="Welcome to Capgemini ";
        //: emoclew to Capgemini
        String[] a = str.split(" ",2);
        String f=new StringBuffer(a[0]).reverse().toString();
        String newstr=f +" "+a[1];
        
        System.out.println("Original:"+ str);
        System.out.println("new str:"+ newstr);
        System.out.println("Try programiz.pro");

	}

}
