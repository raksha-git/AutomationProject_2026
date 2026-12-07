package org.rediff.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.rediff.automation.utilities.ConfigDataProperties;

public class SignUpPage {

	WebDriver driver;

	public SignUpPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}

	public void enterUserNameTextBox(String username) throws Exception {
		System.out.println("Entering Username: " + username);
		WebElement userNameTextBox = driver
				.findElement(By.id(ConfigDataProperties.read_elementData("login_username_id")));
		userNameTextBox.sendKeys(username);
	}

	public void enterPasswordTextBox(String password) throws Exception {
		System.out.println("Entering Password: " + password);
		WebElement userNameTextBox = driver
				.findElement(By.name(ConfigDataProperties.read_elementData("login_password_name")));
		userNameTextBox.sendKeys(password);
	}

	public void clickOnLoginButton() throws Exception {
		System.out.println("Click On Login Button");
		WebElement loginButton = driver
				.findElement(By.className(ConfigDataProperties.read_elementData("login_loginbutton_classname")));
		loginButton.click();
	}

	public void clickOnRememberMeCheckBox() throws Exception {
		System.out.println("Click on Remember Me Checkbox");
		WebElement rememberMeCheckBox = driver
				.findElement(By.cssSelector(ConfigDataProperties.read_elementData("login_remember_me_css")));
		rememberMeCheckBox.click();
	}

}
