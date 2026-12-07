package org.xyz.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoWaits {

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

		Select countryDropdown = new Select(driver.findElement(By.id("country")));
		// country is the id of the country dropdown, use By.id to locate it
		// select is the tag, shows a list of options, so use Select class to handle it

		countryDropdown.selectByVisibleText("United States");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds
		countryDropdown.selectByVisibleText("India");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.xpath("//select[contains(@name,'city')]")),
				"Bangalore")); // wait until city dropdown is populated with "Bangalore"
		
		// wait.until(d -> d.findElement(By.xpath("//select[contains(@name,'city')]")).isDisplayed());
		// wait until city dropdown is displayed

		Select city = new Select(driver.findElement(By.xpath("//select[contains(@name,'city')]")));
		city.selectByVisibleText("Bangalore");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

	}

}
