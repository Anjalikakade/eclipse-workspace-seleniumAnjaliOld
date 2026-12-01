package StringAll;

public class FindSubString {

	public static void main(String[] args) {
        String str ="pune is good city";
        
        System.out.println("Result:"+ isSubStringPresent("pune is good city","pune"));
        System.out.println("Result:"+ isSubStringPresent1("Hii how are you","byy"));
        System.out.println("Result:"+ isSubStringPresent2("just looking wow","just"));
    }
	
	//by Using Contains
    public static boolean isSubStringPresent(String main,String sub)
    {
       return main.contains(sub);
    }
    
    //By using Regular expression
    public static boolean isSubStringPresent1(String main,String sub)
    {
    	return	main.matches(".*"+ sub + ".*");
    }
    
    // by using Index of
    public static boolean isSubStringPresent2(String main,String sub)
    {
    	return main.indexOf(sub)!=-1;
    }

}
