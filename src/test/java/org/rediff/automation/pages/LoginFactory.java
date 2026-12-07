package org.rediff.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginFactory {

	WebDriver driver;

	public LoginFactory(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "login1") // no properties file for this element, so hard coded it here
	WebElement userNameTextBox;

	@FindBy(name = "passwd")
	WebElement passwordTextBox;

	@FindBy(css = "[type = 'checkbox']")
	WebElement rememberMeCheckBox;

	@FindBy(className = "signin-btn")
	WebElement loginButton;

	public void enterUserNameTextBox(String username) throws Exception {
		System.out.println("Entering Username: " + username);
//		WebElement userNameTextBox = driver
//				.findElement(By.id(ConfigDataProperties.read_elementData("login_username_id")));
		userNameTextBox.sendKeys(username);
	}

	public void enterPasswordTextBox(String password) throws Exception {
		System.out.println("Entering Password: " + password);
		passwordTextBox.sendKeys(password);
	}

	public void clickOnLoginButton() throws Exception {
		System.out.println("Click On Login Button");
		loginButton.click();
	}

	public void clickOnRememberMeCheckBox() throws Exception {
		rememberMeCheckBox.click();
	}

}
