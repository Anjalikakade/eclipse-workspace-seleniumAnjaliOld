package AllStringRelate;




public class FindSubString 
{
	public static boolean isSubStringPresernt(String main,String sub)
	{
		
		return main.matches(".*" + sub + ".*");
	}
	
	// OR 
	public static boolean isSubStringPresernt1(String main,String sub)
	{
		
		return main.contains(sub);
	}
	
	//Or
	
	public static boolean isSubStringPresernt2(String main,String sub)
	{
		
		return main.indexOf(sub)!=-1;
	}
	
	public static void main(String[] args) 
	{
		
		System.out.println("Result :"+isSubStringPresernt("Hi how are you","byyy"));
		System.out.println("Result :"+isSubStringPresernt1("Automation test plan","Automation"));
		System.out.println("Result :"+isSubStringPresernt2("my home is near to tree","is"));
	}

}
