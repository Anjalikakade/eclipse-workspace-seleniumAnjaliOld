package AllSalenium.PractiseSelenium;

import org.testng.annotations.BeforeMethod;


public class InheritanceParent 
{
	@BeforeMethod
	public void Before()
	{
		System.out.println("Run me first");
	}
	
	public void toDo()
	{
		System.out.println("Parent Class method");
	}
	
	
}
