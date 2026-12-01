package AllSalenium.PractiseSelenium;

public class InheritanceCommonUtility extends InheritanceP2
{
	int a ;
	//parametirized contractor
	public InheritanceCommonUtility(int a)
	{
		super(a);  // called parent class constrctor
		this.a = a;
	}
	public int increment()
	{
		a=a+1;
		return a;
	}
	
	public int decrement()
	{
		a=a-1;
		return a;
	}

}
