package testngdemo;

import org.testng.annotations.Test;

public class TestScenario3 {

	public void testScenario1() {
		System.out.println("Executing Test Scenario 1");
	}
	
	@Test
	public void first_testcase()
	{
		System.out.println("Executing First Test Case");
	}
	
	@Test(enabled = false) //toggle this to true or false to selectively execute the test case
	public void second_testcase()
	{
		System.out.println("Executing Second Test Case");
	}
	
	@Test
	public void third_testcase()	
	{
		System.out.println("Executing Third Test Case");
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
