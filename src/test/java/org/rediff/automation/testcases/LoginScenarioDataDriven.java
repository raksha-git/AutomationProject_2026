package org.rediff.automation.testcases;

import org.rediff.automation.base.InitiateBrowser;
import org.rediff.automation.data.DataDrivenTestData;
import org.rediff.automation.pages.LoginFactory;
import org.testng.annotations.Test;

public class LoginScenarioDataDriven extends InitiateBrowser {

//	@Test
//	public void tc01_validate_login_functionality_valid_credentials() throws Exception {
//		LoginPage loginPage = new LoginPage(driver);
//		
//		loginPage.enterUserNameTextBox("testuser");
//		loginPage.enterPasswordTextBox("testpassword");
//		loginPage.clickOnRememberMeCheckBox();
//		loginPage.clickOnLoginButton();
//	}

	// loginDataProvider is the name of the data provider method in
	// DataDriveTestData class
	@Test(dataProvider = "loginDataProvider", dataProviderClass = DataDrivenTestData.class)
	public void tc01_validate_login_functionality_valid_credentials(String username, String password) throws Exception {
		LoginFactory loginPage = new LoginFactory(driver);

		loginPage.enterUserNameTextBox(username);
		loginPage.enterPasswordTextBox(password);
		loginPage.clickOnRememberMeCheckBox();
		loginPage.clickOnLoginButton();
	}
}
