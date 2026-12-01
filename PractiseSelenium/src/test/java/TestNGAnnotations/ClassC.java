package TestNGAnnotations;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClassC 
{
	@Test
	public void C1()
	{
		System.out.println("C1 from class C");
	}
	@BeforeTest
	public void BeforeTestA()
	{
		System.out.println("Before All Test @BeforeTest Class ");
	}

}
