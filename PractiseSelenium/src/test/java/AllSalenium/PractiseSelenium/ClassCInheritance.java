package AllSalenium.PractiseSelenium;

public class ClassCInheritance extends ClassBInheritance
{
	public void CMethod()
	{
		System.out.println("ClassC Methods");
	}

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		ClassCInheritance c = new ClassCInheritance();
		c.Amethod();
		c.Bmethod();
		c.CMethod();
	}

}
