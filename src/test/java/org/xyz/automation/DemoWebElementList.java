package org.xyz.automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoWebElementList {
	@Test
	public void testElements() throws InterruptedException {

		// Start Chrome
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		// Open login page
		driver.get("https://saucedemo.com/");

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300)); // wait for 300 seconds for page to load,
																				// if not loaded in 300 seconds, throw
																				// exception

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // this is for all elements, all pages, wait
																			// for 10 seconds if element is not found, page-to-page, if element is not found, wait for 10 seconds, if not found in 10 seconds, throw exception

		// we are in login page, now we will enter username and password and click on login button
		System.out.println(driver.getCurrentUrl()); 
		System.out.println(driver.getTitle());

		Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");

		// Enter username
		WebElement username = driver.findElement(By.id("user-name"));
		Assert.assertEquals(username.getAttribute("placeholder"), "Username"); // is username text box there or not
		username.sendKeys("standard_user");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		// Enter password
		WebElement passwd = driver.findElement(By.id("password"));
		passwd.sendKeys("secret_sauce");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		// Click Login
		WebElement loginButton = driver.findElement(By.id("login-button"));
		Assert.assertEquals(loginButton.getAttribute("value"), "Login");

		System.out.println("Login button location: " + loginButton.getLocation());
		// System.out.println("Page: " + driver.getPageSource());

		loginButton.click();
		Thread.sleep(Duration.ofSeconds(5)); // wait for 2 seconds

//		WebElement prod1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
//		prod1.click();

		List<WebElement> prodList = driver.findElements(By.cssSelector("[class='inventory_item_name ']"));
		System.out.println("Number of products: " + prodList.size());
		System.out.println("Product names:" + prodList.stream().map(WebElement::getText).toList());

		for (WebElement prod : prodList) {
			System.out.println(prod.getText());
		}

		Assert.assertEquals(prodList.get(1).getText(), "Sauce Labs Bike Light"); // Get second product name
		prodList.get(1).click(); // Click on second product
		Thread.sleep(Duration.ofSeconds(5)); // wait for 2 seconds

		// Close browser
		driver.quit();
	}
}
