package demoTestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario8
{

	@Test
	public void first_testcase()
	{
		System.out.println("first_testcase");
		Assert.assertEquals("Hello", "Hello World");
	}
	
	@Test(groups="Sanity")
	public void second_testcase()
	{
		System.out.println("second_testcase");
		Assert.assertEquals("Hello", "Hello World");
	}
	
	@Test(groups="Sanity")
	public void third_testcase()
	{
		System.out.println("third_testcase");
		Assert.assertEquals("Hello", "Hello World");
	}
	
	@Test(groups="Sanity")
	public void forth_testcase()
	{
		System.out.println("forth_testcase");
		Assert.assertEquals("Hello", "Hello World");
	}
	
	@Test(groups="Sanity")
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
