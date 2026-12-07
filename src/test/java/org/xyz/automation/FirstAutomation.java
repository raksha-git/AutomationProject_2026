package org.xyz.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstAutomation {

	WebDriver driver;

	@BeforeMethod
	public void openBrowser() {
		EdgeOptions options = new EdgeOptions();
		options.addArguments("inprivate");
		driver = new EdgeDriver(options);

		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();

		System.out.println(driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Rediffmail - Free Email for Login with Secure Access");
	}

	@AfterMethod
	public void closeBrowser() {
		driver.quit(); // close multiple windows
	}

	@Test
	public void registrationFunctionality() throws InterruptedException {

		driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).click();
		driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("Raksha");
		driver.findElement(By.cssSelector("[placeholder='Enter Rediffmail ID']")).sendKeys("mailmeraksha123");
		driver.findElement(By.cssSelector("[placeholder='Enter password']")).sendKeys("raksha123!");

		// Drop down selection
		Select monthDropdown = new Select(driver.findElement(By.cssSelector("[class='middle month']")));
		// 'middle month' is the class name of the month dropdown, has space, so don't
		// use By.className, use By.cssSelector or XPath instead
		// Select is always the tag for dropdown
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		monthDropdown.selectByIndex(4); // Select APRIL by index (0-based)
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		monthDropdown.selectByValue("05"); // Select MAY by value
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		monthDropdown.selectByVisibleText("JUL"); // Select JULY by visible text
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		monthDropdown.selectByContainsVisibleText("AU"); // Select AUGUST by visible text containing "AUG"
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		Select countryDropdown = new Select(driver.findElement(By.id("country")));
		// country is the id of the country dropdown, use By.id to locate it
		// select is the tag, shows a list of options, so use Select class to handle it

		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		countryDropdown.selectByVisibleText("United States");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		countryDropdown.selectByIndex(5); // 0-based index, select 6th country in the list
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		countryDropdown.selectByValue("99");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		countryDropdown.selectByContainsVisibleText("Qa");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		// countryDropdown.deselectAll(); // deselect all selected options, only works
		// for multi-select dropdowns. this works for list of options with multiple
		// selection enabled, not for single select dropdowns.

	}

	@Test(enabled = false)
	public void loginFunctionality() throws InterruptedException {

//		ChromeOptions options1 = new ChromeOptions();
//		options1.addArguments("incognito");
//		WebDriver driver1 = new ChromeDriver(options1);

		Assert.assertEquals(driver.findElement(By.xpath("//lable[text()='Rediffmail ID :']")).getText(),
				"Rediffmail ID ");

		WebElement userNameTextBox = driver.findElement(By.id("login1"));
		userNameTextBox.sendKeys("testuser");

		userNameTextBox.clear(); // clear existing test
		userNameTextBox.sendKeys("testuser1");

		driver.findElement(By.name("passwd")).sendKeys("testpassword");

		WebElement checkBox = driver.findElement(By.cssSelector("[type='checkbox']"));
		if (checkBox.isSelected()) {
			checkBox.click(); // uncheck the checkbox if it is already checked
		}

//		if (driver.findElement(By.className("signin-btn")).isEnabled()) {
//			driver.findElement(By.className("signin-btn")).click();
		// driver.findElement(By.className("signin-btn")).isDisplayed())
//		}

		/*
		 * driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).click()
		 * ;
		 * 
		 * driver.navigate().back();// back button
		 * 
		 * Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds
		 * 
		 * driver.navigate().forward();// forward button
		 * 
		 * Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds
		 * 
		 * driver.navigate().refresh();// refresh button
		 * 
		 * Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds
		 * 
		 * // driver2.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi"); //
		 * unlike get, navigate.to() can be used to navigate to a new URL without //
		 * closing the current page.
		 * 
		 * // driver2.close(); //will close only one open window //driver2.quit(); //
		 * will close all open windows
		 * 
		 * System.out.println("Login functionality executed successfully.");
		 */
	}

}
