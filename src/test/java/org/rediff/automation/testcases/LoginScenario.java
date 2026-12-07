package org.rediff.automation.testcases;

import org.rediff.automation.base.InitiateBrowser;
import org.rediff.automation.pages.LoginFactory;
import org.rediff.automation.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginScenario extends InitiateBrowser {

//	@Test
//	public void tc01_validate_login_functionality_valid_credentials() throws Exception {
//		LoginPage loginPage = new LoginPage(driver);
//		
//		loginPage.enterUserNameTextBox("testuser");
//		loginPage.enterPasswordTextBox("testpassword");
//		loginPage.clickOnRememberMeCheckBox();
//		loginPage.clickOnLoginButton();
//	}

	@Test
	public void tc01_validate_login_functionality_valid_credentials() throws Exception {
		LoginFactory loginPage = new LoginFactory(driver);

		loginPage.enterUserNameTextBox("testuser");
		loginPage.enterPasswordTextBox("testpassword");
		loginPage.clickOnRememberMeCheckBox();
		loginPage.clickOnLoginButton();
	}

}
