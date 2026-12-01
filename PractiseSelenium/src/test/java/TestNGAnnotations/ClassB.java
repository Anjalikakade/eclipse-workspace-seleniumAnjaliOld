package TestNGAnnotations;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ClassB 
{
	@BeforeSuite
	public void BeforeSuite()
	{
		System.out.println("Before Class Suite @BeforeSuite");
	
	}
	@BeforeClass
	public void Beforeclass()
	{
		System.out.println("Before Class B");
	
	}
	@Test
	public void B1()
	{
		System.out.println("B1 from class B");
	}
	@Test
	public void B2()
	{
		System.out.println("B2 from class B");
	}

	@Test
	public void B3()
	{
		System.out.println("B3 from class B");
	}
	@Test
	public void B4()
	{
		System.out.println("B4 from class B");
	}
}
