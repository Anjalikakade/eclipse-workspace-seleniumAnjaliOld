package TestNGAnnotations;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClassA 
{
	
	@BeforeClass
	public void Beforeclass()
	{
		System.out.println("Before Class @BeforeClass"
				+ " A");
	
	}
	@Test
	public void A1()
	{
		System.out.println("A1 from class A");
	}
	@Test
	public void A2()
	{
		System.out.println("A2 from class A");
	}

	@Test
	public void A3()
	{
		System.out.println("A3 from class A");
	}
	@Test
	public void A4()
	{
		System.out.println("A4 from class A");
	}

}
