package org.rediff.automation.data;

import org.testng.annotations.DataProvider;

public class DataDrivenTestData {
	
	@DataProvider(name = "loginDataProvider")
	public Object[][] loginDataProvider() {
		// This method will provide the data for the test case
		// You can use any data source like Excel, CSV, Database, etc.
		// For simplicity, we will use hard coded data here.
		Object[][] data = new Object[2][2];
		data[0][0] = "testuser1";
		data[0][1] = "testpassword1";
		data[1][0] = "testuser2";
		data[1][1] = "testpassword2";
		//two sets of data for the test case, both will get executed one after the other, 
		// two test cases will be executed, one for each set of data, decision table technique, data driven testing, parameterized testing

		return data;
	}
	
	@DataProvider(name = "signuDataProvider")
	public Object[][] signupDataProvider() {
		// This can be used for signup data, for example, full name, email, password, confirm password, etc.
		Object[][] data = new Object[2][2];
		data[0][0] = "john seo";
		data[0][1] = "john@gmail.com";
		data[1][0] = "pass1234";
		data[1][1] = "pass1234";
		//login for rediffmail.com. Full Name, Email, Password, Confirm Password, and other things can be provided.

		return data;
	}


}
