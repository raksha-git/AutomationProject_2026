package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario {

	public void testScenario1() {
		System.out.println("Executing Test Scenario 1");
	}
	
	@Test
	public void first_testcase()
	{
		System.out.println("Executing First Test Case");
		Assert.assertEquals("Hello", "Hello TestNG");//failing the test case to check the report
	}
	
	@Test
	public void second_testcase()
	{
		System.out.println("Executing Second Test Case");
		Assert.assertEquals("Hello", "Hello TestNG", "This test result is not matching with the expected result - FAIL");

	}
	
	@Test
	public void third_testcase()	
	{
		System.out.println("Executing Third Test Case");
		Assert.assertEquals("Hello", "Hello", "This test result is matching with the expected result - PASS");

	}
	
	@Test
	public void fourth_testcase()
	{
		System.out.println("Executing Fourth Test Case");
	}
	
	@Test
	public void fifth_testcase()
	{
		System.out.println("Executing Fifth Test Case");
	}
	
	@Test
	public void sixth_testcase()
	{
		System.out.println("Executing Sixth Test Case");
	}
}
