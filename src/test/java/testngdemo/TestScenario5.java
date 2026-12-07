package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario5 {

	public void testScenario1() {
		System.out.println("Executing Test Scenario 1");
	}

	@Test(groups = "Regression")
	public void first_testcase() {
		System.out.println("Executing First Test Case");

		System.out.println("Step 1");
		Assert.assertEquals(true, true, "Intentional Pass");

		System.out.println("Step 2");
		Assert.assertEquals(true, false, "Intentional Failure"); // fail here, hard assertion, doesn't go further

		System.out.println("Step 3");
		Assert.assertEquals(true, false, "Intentional Failure");

		System.out.println("Step 4");
		Assert.assertEquals(true, false, "Intentional Failure");

	}

	@Test(groups = { "Regression", "Sanity" })
	public void second_testcase() {
		System.out.println("Executing Second Test Case");

		System.out.println("Step 1");
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(true, false, "Intentional Failure");

		System.out.println("Step 2");
		softAssert.assertEquals(true, false, "Intentional Failure");

		System.out.println("Step 3");
		softAssert.assertEquals(true, false, "Intentional Failure");

		System.out.println("Step 4");
		softAssert.assertEquals(true, false, "Intentional Failure");

		System.out.println("Step 5");
		softAssert.assertEquals(true, false, "Intentional Failure");

		softAssert.assertAll(); // This will report all the failures at once
	}

	@Test(groups = "Sep2026_Relese")
	public void third_testcase() {
		System.out.println("Executing Third Test Case");
	}

	@Test(groups = "Smoke")
	public void fourth_testcase() {
		System.out.println("Executing Fourth Test Case");
	}

	@Test(groups = {"Regression","Sanity"})
	public void fifth_testcase() {
		System.out.println("Executing Fifth Test Case");
	}

	@Test(groups = {"Smoke","Sanity"})
	public void sixth_testcase() {
		System.out.println("Executing Sixth Test Case");
	}
}
