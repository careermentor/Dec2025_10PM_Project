package demoTestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario2
{

	@Test
	public void first_testcase()
	{
		//step1
		
		System.out.println("first_testcase");
		
		//Assert.assertEquals("Hello", "Hello World"); //failed - hard assertion - it stop here to execute further
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("Hello", "Hello World");
		
		System.out.println("step1 executed successfully!");
		
		//step2:
		
		sa.assertEquals("Hello", "Hello World"); //failed - hard assertion
		
		System.out.println("step2 executed successfully!");
		
		sa.assertAll();
	}
	
	@Test
	public void second_testcase()
	{
		System.out.println("second_testcase");
	}
	
	@Test
	public void third_testcase()
	{
		System.out.println("third_testcase");
		
		Assert.assertEquals("Hello", "Hello World");
	}
	
	@Test
	public void forth_testcase()
	{
		System.out.println("forth_testcase");
	}
	
	@Test
	public void fifth_testcase()
	{
		System.out.println("fifth_testcase");
		Assert.assertEquals("Hello", "Hello World");
	}
	
	@Test
	public void sixth_testcase()
	{
		System.out.println("sixth_testcase");
	}
	
}
