package AllSalenium.PractiseSelenium;

import org.testng.annotations.Test;

public class InheritanceChild extends InheritanceParent
{

	@Test
	public void main()
	{
		int a;
		toDo();
		InheritanceCommonUtility v = new InheritanceCommonUtility(3);
		System.out.println("Sum :" + v.increment());
		System.out.println("Decrement :" + v.decrement());
		System.out.println("multiplication :" + v.multi());
		
	}

}
