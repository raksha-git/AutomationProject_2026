package testngdemo;

import org.testng.annotations.Test;

public class TestScenario2 {

	public void testScenario1() {
		System.out.println("Executing Test Scenario 1");
	}
	
	@Test(priority = 1)
	public void first_testcase()
	{
		System.out.println("Executing First Test Case");
	}
	
	@Test(priority = 2)
	public void second_testcase()
	{
		System.out.println("Executing Second Test Case");
	}
	
	@Test(priority = 0)
	public void third_testcase()	
	{
		System.out.println("Executing Third Test Case");
	}
	
	@Test
	public void fourth_testcase()
	{
		System.out.println("Executing Fourth Test Case");
	}
	
	@Test(priority = -1)
	public void fifth_testcase()
	{
		System.out.println("Executing Fifth Test Case");
	}
	
	@Test(priority = -2)
	public void sixth_testcase()
	{
		System.out.println("Executing Sixth Test Case");
	}
}
